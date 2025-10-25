package demo4;

import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class MultiThreadHttpServer {
    public static void main(String[] args) {
        // 设置默认网站根目录为src/webroot
        String webRoot = "./src/webroot";
        if (args.length > 0) {
            webRoot = args[0];
        } else {
            System.out.println("未指定网站根目录，使用默认目录: " + webRoot);
        }

        try {
            // 监听7000端口
            ServerSocket serverSocket = new ServerSocket(7000);
            System.out.println("=== 服务器启动信息 ===");
            System.out.println("服务器启动成功，监听端口：7000");
            System.out.println("网站根目录：" + webRoot);
            System.out.println("服务器地址：" + InetAddress.getLocalHost().getHostAddress() + ":7000");
            System.out.println("========================\n");

            while (true) {
                // 接收客户端连接（阻塞方法）
                Socket clientSocket = serverSocket.accept();
                System.out.println("=== 新的TCP连接 ===");
                System.out.println("客户端地址：" + clientSocket.getInetAddress().getHostAddress() + ":" + clientSocket.getPort());
                System.out.println("服务器地址：" + clientSocket.getLocalAddress().getHostAddress() + ":" + clientSocket.getLocalPort());
                System.out.println("连接建立时间：" + new java.util.Date());
                
                // 显示TCP连接信息（模拟）
                System.out.println("TCP连接信息：");
                System.out.println("  - 本地接收窗口大小：" + clientSocket.getReceiveBufferSize() + " 字节");
                System.out.println("  - 远程发送窗口大小：" + clientSocket.getSendBufferSize() + " 字节");
                System.out.println("  - SO_TIMEOUT：" + clientSocket.getSoTimeout() + " 毫秒");
                System.out.println("==================\n");

                // 为每个连接创建独立线程处理
                new Thread(new RequestHandler(clientSocket, webRoot)).start();
            }
        } catch (Exception e) {
            System.err.println("服务器启动失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}