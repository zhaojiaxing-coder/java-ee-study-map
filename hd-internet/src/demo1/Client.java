package demo1;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        // 定义服务器的IP地址和端口号
        String serverAddress = "127.0.0.1"; // 本地测试用 localhost
        int port = 12341; // 对应实验中的端口号

        Socket socket = null;
        try {
            // 1. 创建客户端套接字并连接到服务器 (对应 Winsock 的 socket() 和 connect())
            socket = new Socket(serverAddress, port);
            System.out.println("已连接到服务器：" + serverAddress + ":" + port);

            // 2. 获取输入输出流 (对应 Winsock 的 send() 和 recv())
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 3. 从控制台读取用户输入并发送给服务器
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
            String userInput;
            System.out.println("请输入消息（输入 'exit' 退出）：");
            while ((userInput = consoleReader.readLine()) != null) {
                // 发送消息给服务器
                out.println(userInput);
                // 接收服务器的回复
                String response = in.readLine();
                System.out.println("服务器回复：" + response);
                if (userInput.equals("exit")) {
                    break;
                }
                System.out.println("请输入消息（输入 'exit' 退出）：");
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 4. 关闭套接字 (对应 Winsock 的 closesocket())
            try {
                if (socket != null) socket.close();
                System.out.println("客户端已关闭");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}