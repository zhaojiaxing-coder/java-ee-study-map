

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws UnknownHostException, IOException, InterruptedException {
        Socket socket = new Socket("127.0.0.1", 9000);
        System.out.println("已连接服务器");

        Scanner scan = new Scanner(System.in);
        System.out.println("请输入要传送的数据：");
        String data = scan.next();
        scan.close();

        OutputStream out = socket.getOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(out);
        InputStream in = socket.getInputStream();
        DataInputStream dataInputStream = new DataInputStream(in);

        // 包装开始和结束标记
        data = "$" + data + "$";

        // 发送开始信号并等待确认
        while (true) {
            System.out.println("发送帧开始信号：$");
            dataOutputStream.writeUTF(data.charAt(0) + "");
            if (dataInputStream.readUTF().equals("$")) {
                System.out.println("收到服务器确认，开始发送数据");
                break;
            }
        }

        // 逐个发送数据字符（忽略前后的$）
        for (int i = 1; i < data.length() - 1; i++) {
            char currentChar = data.charAt(i);
            String frame = crc(currentChar); // 生成帧：二进制,校验码
            System.out.println("Client: 发送字符 '" + currentChar + "'，帧内容：" + frame);
            dataOutputStream.writeUTF(frame);

            Thread.sleep(1000); // 等待服务器响应

            String response = dataInputStream.readUTF();
            if (response.equals("ack" + i)) {
                System.out.println("Client: 收到确认帧 " + response + "，继续发送下一字符");
            } else if (response.equals("nak")) {
                System.out.println("Client: 数据错误，重传当前字符");
                i--; // 重传当前字符
            } else if (response.equals("lose")) {
                System.out.println("Client: 数据丢失，重传当前字符");
                i--; // 重传当前字符
            }
        }

        // 发送结束信号并等待确认
        while (true) {
            System.out.println("发送帧结束信号：$");
            dataOutputStream.writeUTF(data.charAt(data.length() - 1) + "");
            if (dataInputStream.readUTF().equals("$")) {
                System.out.println("收到服务器确认，数据发送结束");
                break;
            }
        }

        // 关闭资源
        dataOutputStream.close();
        dataInputStream.close();
        socket.close();
    }

    // 生成字符的二进制及CRC校验码（格式：二进制,校验码）
    public static String crc(char a) {
        int num = a;
        // 十进制转二进制（补全为8位，便于处理）
        String bin = Integer.toBinaryString(num);
        // 若不足8位，前面补0（ASCII字符范围0-127，最多7位，补全为8位）
        while (bin.length() < 8) {
            bin = "0" + bin;
        }
        // 生成CRC校验码（调用工具类）
        String checkCode = Tools.isRightData(bin, "1011", null);
        return bin + "," + checkCode;
    }
}