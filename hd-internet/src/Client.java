import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class Client {
    private static final String SERVER_ADDRESS = "127.0.0.1"; // 服务器地址
    private static final int SERVER_PORT = 9000; // 服务器端口
    private static final int TIMEOUT = 3000; // 超时时间3秒

    public static void main(String[] args) throws IOException {
        // 连接服务器
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT)) {
            socket.setSoTimeout(TIMEOUT); // 设置超时时间
            log("已连接服务器（超时时间3秒）");

            // 获取输入数据
            Scanner scanner = new Scanner(System.in);
            log("请输入要传输的数据：");
            String data = "$" + scanner.next() + "$"; // 包装开始/结束信号
            scanner.close();

            // 初始化流：输出流（DataOutputStream）和输入流（DataInputStream）
            try (DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                 DataInputStream in = new DataInputStream(socket.getInputStream())) {

                // 发送并确认开始信号
                if (!sendStartSignal(out, in)) {
                    log("开始信号确认失败，退出程序！");
                    return;
                }

                // 逐个发送数据帧
                if (!sendDataFrames(out, in, data)) {
                    log("数据传输失败，退出程序！");
                    return;
                }

                // 发送并确认结束信号
                if (!sendEndSignal(out, in)) {
                    log("结束信号确认失败，退出程序！");
                    return;
                }

                log("数据传输完成！");
            }
        }
    }

    // 发送开始信号并等待确认
    private static boolean sendStartSignal(DataOutputStream out, DataInputStream in) throws IOException {
        return sendSignal(out, in, "发送开始信号：$", "$"); // 使用通用的信号发送方法
    }

    // 发送结束信号并等待确认
    private static boolean sendEndSignal(DataOutputStream out, DataInputStream in) throws IOException {
        return sendSignal(out, in, "发送结束信号：$", "$"); // 使用通用的信号发送方法
    }

    // 通用的信号发送和确认方法
    private static boolean sendSignal(DataOutputStream out, DataInputStream in, String logMessage, String expectedResponse) throws IOException {
        while (true) {
            log(logMessage); // 打印发送信号的日志
            out.writeUTF("$"); // 发送信号
            try {
                // 等待服务器确认
                if (in.readUTF().equals(expectedResponse)) {
                    log("收到服务器确认，信号发送成功！");
                    return true; // 收到确认，返回成功
                }
            } catch (SocketTimeoutException e) {
                log("信号确认超时，重发..."); // 超时未收到确认，重新发送信号
            }
        }
    }

    // 逐个发送数据帧，并处理确认、否定和丢失的帧
    private static boolean sendDataFrames(DataOutputStream out, DataInputStream in, String data) throws IOException {
        // 从第二个字符开始（忽略前后的$符号）
        for (int i = 1; i < data.length() - 1; i++) {
            char c = data.charAt(i); // 获取当前字符
            String frame = generateFrame(c); // 生成数据帧（包含二进制和CRC校验码）
            log("发送字符：'" + c + "', 数据帧：" + frame);
            out.writeUTF(frame); // 发送数据帧

            // 等待确认、否定或丢失的响应
            if (!waitForAcknowledgment(in, i)) {
                return false; // 如果遇到重传，返回失败
            }
        }
        return true;
    }

    // 等待确认帧，处理确认、否定或丢失
    private static boolean waitForAcknowledgment(DataInputStream in, int frameIndex) throws IOException {
        while (true) {
            try {
                String response = in.readUTF(); // 等待服务器的响应
                if (response.equals("ack" + frameIndex)) { // 确认帧
                    log("收到确认帧：ack" + frameIndex + "，继续下一帧");
                    return true; // 收到确认，继续下一帧
                } else if (response.equals("nak")) { // 否定帧
                    log("收到否定帧：nak，重传当前帧");
                    return false; // 否定帧，重传当前帧
                } else if (response.equals("lose")) { // 丢失帧
                    log("收到丢失通知：lose，重传当前帧");
                    // 模拟超时等待后重传当前帧
                    log("等待超时，准备重传当前帧");
                    Thread.sleep(TIMEOUT); // 等待超时（模拟延迟）
                    return false; // 丢失帧，重传当前帧
                }
            } catch (SocketTimeoutException | InterruptedException e) {
                log("超时未收到确认（确认帧丢失），重传当前帧");
                return false; // 超时，重传当前帧
            }
        }
    }

    // 生成数据帧（二进制+CRC校验码）
    private static String generateFrame(char c) {
        int ascii = c;
        String binary = String.format("%8s", Integer.toBinaryString(ascii)).replace(' ', '0'); // 8位二进制
        String crcCode = CRC.crcCheck(binary, "1011", null); // 生成CRC校验码
        return binary + "," + crcCode; // 返回数据帧（包括二进制和CRC校验码）
    }

    // 日志输出方法
    private static void log(String msg) {
        System.out.println("客户端：" + msg); // 打印日志
    }
}
