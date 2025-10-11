package d2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;
import java.util.Scanner;

import static d2.ARQUtils.*;


/**
 * 停止等待ARQ协议 - 客户端
 * 角色：主动发送数据帧到服务器，接收服务器的确认帧，超时重发
 */
public class Client {
    public static void main(String[] args) {
        try (DatagramSocket clientSocket = new DatagramSocket(CLIENT_PORT)) {
            clientSocket.setSoTimeout(TIMEOUT); // 客户端超时设置（未收到确认则重发）
            InetAddress serverAddr = InetAddress.getByName(SERVER_IP);
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int V_S = 0; // 客户端发送状态变量（初始为0，遵循协议）
            String currentData; // 客户端要发送的数据

            System.out.println("=== 客户端启动（主动发送数据）===");
            System.out.println("提示：输入要发送给服务器的数据（输入\"exit\"结束）");

            // 循环获取用户输入并发送给服务器
            while (true) {
                System.out.print("\n请输入待发送数据：");
                currentData = scanner.nextLine();
                if ("exit".equalsIgnoreCase(currentData)) break;

                boolean isAcked = false; // 标记当前帧是否已被服务器确认
                while (!isAcked) {
                    int N_S = V_S; // 当前发送帧的序号（N(S) = V(S)）
                    byte[] dataFrame = buildDataFrame(N_S, currentData);
                    int frameCRC = calculateCRC32(currentData.getBytes());

                    // 打印客户端发送的帧信息
                    System.out.printf("【客户端】发送帧 - 序号：%d，数据：%s，校验码（十六进制）：%s%n",
                            N_S, currentData, Integer.toHexString(frameCRC).toUpperCase());

                    // 模拟客户端发送帧丢失（丢失则不实际发送）
                    if (random.nextDouble() < FRAME_LOSS_PROB) {
                        System.out.println("【模拟】客户端发送的帧丢失，未送达服务器");
                    } else {
                        // 实际发送帧到服务器
                        DatagramPacket sendPacket = new DatagramPacket(
                                dataFrame, dataFrame.length, serverAddr, SERVER_PORT);
                        clientSocket.send(sendPacket);
                    }

                    // 等待服务器的确认帧
                    byte[] ackBuf = new byte[1024];
                    DatagramPacket ackPacket = new DatagramPacket(ackBuf, ackBuf.length);

                    try {
                        // 接收服务器返回的确认帧
                        clientSocket.receive(ackPacket);
                        String ackStr = new String(ackPacket.getData(), 0, ackPacket.getLength());
                        int ackNum = Integer.parseInt(ackStr);
                        System.out.printf("【客户端】收到服务器确认帧 - 确认号：%d%n", ackNum);

                        // 判断确认是否有效（有效条件：确认号 = 1 - V(S)）
                        if (ackNum == 1 - V_S) {
                            System.out.println("【客户端】确认有效，准备发送下一帧");
                            V_S = 1 - V_S; // 更新发送状态变量
                            isAcked = true;
                        } else {
                            System.out.println("【客户端】确认无效（确认号不匹配），继续等待");
                        }

                    } catch (Exception e) {
                        // 超时未收到确认，重发当前帧
                        System.out.println("【客户端】超时未收到服务器确认，准备重发当前帧");
                    }
                }
            }

            scanner.close();
            System.out.println("\n=== 客户端关闭 ===");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}