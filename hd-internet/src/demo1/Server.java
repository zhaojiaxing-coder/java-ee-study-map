package demo1;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {

        int port = 12341; // 对应实验中的端口号
        ServerSocket serverSocket = null;
        Socket clientSocket = null;

        try {
            // 1. 创建服务器套接字 (对应 Winsock 的 socket() 和 bind())
            serverSocket = new ServerSocket(port);
            System.out.println("服务器已启动，监听端口：" + port);

            // 2. 监听客户端连接 (对应 Winsock 的 listen() 和 accept())
            clientSocket = serverSocket.accept();
            System.out.println("客户端已连接：" + clientSocket.getInetAddress().getHostAddress());

            // 3. 获取输入输出流 (对应 Winsock 的 recv() 和 send())
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // 4. 接收客户端消息并回复
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("收到客户端消息：" + message);
                // 回复客户端
                out.println("服务器收到消息：" + message);
                if (message.equals("exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 5. 关闭套接字 (对应 Winsock 的 closesocket())
            try {
                if (clientSocket != null) clientSocket.close();
                if (serverSocket != null) serverSocket.close();
                System.out.println("服务器已关闭");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}