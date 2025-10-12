import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class Server {
    private static final int NUM_SCENES = 3;  // 三个场景
    private static final String CRC_GENERATOR = "1011"; // CRC 校验生成多项式

    public static void main(String[] args) throws IOException {
        // 启动服务器，监听端口9000
        ServerSocket serverSocket = new ServerSocket(9000);
        log("服务器启动，监听端口9000，等待客户端连接...");

        // 等待客户端连接
        Socket socket = serverSocket.accept();
        log("客户端已连接（" + socket.getInetAddress() + "）");

        // 使用 DataInputStream 和 DataOutputStream 进行数据传输
        try (DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {

            String receivedData = "";  // 存储接收到的数据
            int frameSeq = 1;  // 当前帧序号
            boolean transferStarted = false;  // 传输是否开始
            Map<Integer, Boolean> receivedFrames = new HashMap<>();  // 记录已接收的帧

            // 按顺序执行三个场景
            int sceneIndex = 0;

            // 持续监听客户端发送的数据，直到传输结束
            while (sceneIndex < NUM_SCENES) {
                try {
                    String clientData = in.readUTF();

                    // 处理开始/结束信号（$）
                    if (clientData.equals("$")) {
                        out.writeUTF("$");
                        if (!transferStarted) {
                            transferStarted = true;
                            log("收到开始信号，准备接收数据");
                            continue; // 继续接收数据
                        } else {
                            log("收到结束信号，传输终止");
                            break; // 结束传输
                        }
                    }

                    // 解析数据帧（二进制,校验码）
                    String[] parts = clientData.split(",");
                    String binary = parts[0];  // 数据帧的二进制部分
                    String crcCode = parts[1]; // 校验码
                    char dataChar = (char) binaryToDecimal(Long.parseLong(binary)); // 将二进制转换为字符

                    log("收到数据帧：二进制=" + binary + "，字符='" + dataChar + "', 校验码=" + crcCode);

                    // 根据场景索引选择当前场景并处理
                    log("触发场景：" + getSceneDesc(sceneIndex));
                    switch (sceneIndex) {
                        case 0:  // 场景1：正常数据帧
                            handleNormalFrame(binary, crcCode, frameSeq, receivedFrames, out, dataChar);
                            frameSeq++;  // 下一帧
                            break;
                        case 1:  // 场景2：错误帧
                            handleErrorFrame(binary, crcCode, out);
                            break;
                        case 2:  // 场景3：数据帧丢失
                            handleFrameLoss(out);
                            break;
                    }

                    // 处理重复帧：客户端可能重传数据帧
                    if (receivedFrames.containsKey(frameSeq)) {
                        log("检测到重复帧，再次发送确认：ack" + frameSeq);
                        out.writeUTF("ack" + frameSeq); // 再次发送确认帧
                    }

                    log(""); // 场景间空格

                } catch (Exception e) {
                    log("处理异常：" + e.getMessage());
                }

                // 处理完一个场景后，切换到下一个场景
                sceneIndex++;
            }

            // 输出传输结果
            log("===== 传输结果 =====");
            log("服务器最终接收数据：" + receivedData);

        } finally {
            serverSocket.close(); // 关闭服务器套接字
        }
    }

    // 正常数据帧处理：校验通过并发送ACK
    private static void handleNormalFrame(String binary, String crcCode, int frameSeq,
                                          Map<Integer, Boolean> receivedFrames, DataOutputStream out, char dataChar) throws IOException {
        // 校验数据帧的CRC
        String crcResult = CRC.crcCheck(binary, CRC_GENERATOR, crcCode);
        if (crcResult.isEmpty()) {  // CRC 校验通过
            log("CRC校验通过，数据正确");
            receivedFrames.put(frameSeq, true);  // 记录已接收的帧
            out.writeUTF("ack" + frameSeq);  // 发送确认帧
            log("发送确认帧：ack" + frameSeq);
        }
    }

    // 错误帧处理：模拟错误帧并发送NAK
    private static void handleErrorFrame(String binary, String crcCode, DataOutputStream out) throws IOException {
        // 模拟错误：修改校验码的最后一位
        String modifiedCrc = flipLastBit(crcCode);
        log("模拟数据错误：校验码被修改为" + modifiedCrc);
        String crcResult = CRC.crcCheck(binary, CRC_GENERATOR, modifiedCrc);
        if (!crcResult.isEmpty()) {  // CRC 校验失败
            log("CRC校验失败，数据错误");
            out.writeUTF("nak");  // 发送否定帧
            log("发送否定帧：nak");
        }
    }

    // 数据帧丢失处理：发送丢失通知
    private static void handleFrameLoss(DataOutputStream out) throws IOException {
        log("模拟数据帧丢失：未收到有效数据");
        out.writeUTF("lose");  // 发送丢失通知
        log("发送丢失通知：lose");
    }

    // 二进制转十进制：将二进制数转换为十进制整数
    private static int binaryToDecimal(long binary) {
        int decimal = 0, i = 0;
        while (binary != 0) {
            decimal += (int) ((binary % 10) * Math.pow(2, i++)); // 按位处理
            binary /= 10;
        }
        return decimal;
    }

    // 翻转校验码最后一位（模拟错误）：修改最后一位（0变1或1变0）
    private static String flipLastBit(String crc) {
        if (crc.isEmpty()) return crc;
        return crc.substring(0, crc.length() - 1) + (crc.charAt(crc.length() - 1) == '0' ? '1' : '0');
    }

    // 获取场景描述：根据场景索引返回场景描述
    private static String getSceneDesc(int sceneIndex) {
        return switch (sceneIndex) {
            case 0 -> "正常数据帧";
            case 1 -> "错误帧";
            case 2 -> "数据帧丢失";
            default -> "未知场景";
        };
    }

    // 移除时间戳的日志，仅保留内容
    private static void log(String msg) {
        System.out.println("服务器：" + msg);
    }
}
