package d2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

import static d2.ARQUtils.*;

/**
 * 停止等待ARQ协议 - 服务器
 * 角色：被动监听端口，接收客户端帧，校验后发送确认帧
 */
public class Server {
    public static void main(String[] args) {
        try (DatagramSocket serverSocket = new DatagramSocket(SERVER_PORT)) {
            InetAddress clientAddr = InetAddress.getByName(SERVER_IP); // 客户端IP（本地测试）
            Random random = new Random();

            int V_R = 0; // 服务器接收状态变量（初始为0，遵循协议）
            System.out.println("=== 服务器启动（被动监听客户端）===");
            System.out.println("服务器监听端口：" + SERVER_PORT);

            // 循环监听客户端发送的帧
            while (true) {
                // 等待接收客户端的帧
                byte[] frameBuf = new byte[1024];
                DatagramPacket framePacket = new DatagramPacket(frameBuf, frameBuf.length);
                serverSocket.receive(framePacket); // 阻塞，直到收到客户端帧

                // 解析客户端发送的帧
                ARQUtils.Frame clientFrame = parseDataFrame(framePacket.getData());
                System.out.printf("\n【服务器】收到客户端帧 - 序号：%d，数据：%s，接收校验码（十六进制）：%s%n",
                        clientFrame.seqNum, clientFrame.info, Integer.toHexString(clientFrame.crc).toUpperCase());

                // 校验帧的CRC（判断数据是否正确）
                int calcCRC = calculateCRC32(clientFrame.info.getBytes());
                boolean isCRCCorrect = (calcCRC == clientFrame.crc);
                System.out.printf("【服务器】CRC校验 - 计算值：%s，是否正确：%b%n",
                        Integer.toHexString(calcCRC).toUpperCase(), isCRCCorrect);

                // 模拟客户端帧错误（篡改数据使CRC失效）
                if (random.nextDouble() < FRAME_ERROR_PROB && isCRCCorrect) {
                    isCRCCorrect = false;
                    System.out.println("【模拟】客户端帧错误（数据被篡改），CRC校验失败");
                }

                // 处理客户端帧（遵循停止等待协议）
                if (isCRCCorrect) {
                    if (clientFrame.seqNum == V_R) {
                        // 帧有效：提交数据到“上层”（这里用打印模拟）
                        System.out.printf("【服务器】帧有效，序号匹配（期望：%d，收到：%d），已提交上层数据%n",
                                V_R, clientFrame.seqNum);
                        V_R = 1 - V_R; // 更新接收状态变量
                    } else {
                        System.out.printf("【服务器】帧序号不匹配（期望：%d，收到：%d），丢弃帧%n",
                                V_R, clientFrame.seqNum);
                    }
                } else {
                    System.out.println("【服务器】CRC校验失败，丢弃客户端帧");
                }

                // 向客户端发送确认帧（确认号 = 当前接收状态变量V(R)）
                int ackNum = V_R;
                String ackStr = String.valueOf(ackNum);
                byte[] ackBytes = ackStr.getBytes();
                System.out.printf("【服务器】发送确认帧给客户端 - 确认号：%d%n", ackNum);

                // 模拟服务器确认帧丢失（丢失则不实际发送）
                if (random.nextDouble() < ACK_LOSS_PROB) {
                    System.out.println("【模拟】服务器确认帧丢失，未送达客户端");
                } else {
                    DatagramPacket ackPacket = new DatagramPacket(
                            ackBytes, ackBytes.length, clientAddr, CLIENT_PORT);
                    serverSocket.send(ackPacket);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}