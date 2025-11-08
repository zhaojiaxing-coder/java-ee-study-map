

import java.io.*;
import java.net.*;
import java.util.*;

public class Port {
    // 定义所有主机MAC地址
    private static final String[] MAC_ADDRESSES = {"A", "B", "C", "D", "E", "F", "G", "H"};
    private static final String[] BRIDGE_NAMES = {"Bridge1", "Bridge2"};
    private static final Random RANDOM = new Random();
    private static int messageCount = 0;

    public static void main(String[] args) {
        Socket socket = null;
        PrintWriter out = null;
        BufferedReader in = null;
        int retries = 0;
        final int MAX_RETRIES = 3;
        final int RETRY_DELAY = 2000;

        // 连接重试机制
        while (retries < MAX_RETRIES) {
            try {
                socket = new Socket("localhost", 1234);
                out = new PrintWriter(socket.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                System.out.println("连接多网桥服务器成功");
                System.out.println("网络拓扑：");
                System.out.println("网桥1: A,B->端口1; C,D->端口2; G->端口3; H->端口4");
                System.out.println("网桥2: C,D->端口1; E,F->端口2");
                break;
            } catch (IOException e) {
                retries++;
                System.err.println("连接失败，尝试第 " + retries + " 次重连...");
                try {
                    Thread.sleep(RETRY_DELAY);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (socket == null) {
            System.err.println("无法连接服务器，程序退出");
            return;
        }

        // 定时发送随机消息
        Timer timer = new Timer();
        PrintWriter finalOut = out;
        BufferedReader finalIn = in;
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                try {
                    String message = generateRandomMessage();
                    messageCount++;
                    System.out.println("\n[" + messageCount + "] 发送: " + message);
                    finalOut.println(message);

                    // 接收响应
                    String response = finalIn.readLine();
                    if (response != null) {
                        System.out.println("服务器响应: " + response);
                    }
                } catch (IOException e) {
                    System.err.println("发送/接收异常: " + e.getMessage());
                }
            }
        }, 0, 2000); // 每2秒发送一次

        // 运行2分钟后自动退出
        try {
            Thread.sleep(120000);
            timer.cancel();
            socket.close();
            System.out.println("\n客户端运行结束，共发送 " + messageCount + " 条消息");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 生成随机消息
    private static String generateRandomMessage() {
        // 随机选择网桥
        String bridgeName = BRIDGE_NAMES[RANDOM.nextInt(BRIDGE_NAMES.length)];

        // 根据选择的网桥确定可用的主机MAC
        String[] availableMACs;
        if ("Bridge1".equals(bridgeName)) {
            // 网桥1连接的主机：A, B, C, D, G, H
            availableMACs = new String[]{"A", "B", "C", "D", "G", "H"};
        } else {
            // 网桥2连接的主机：C, D, E, F
            availableMACs = new String[]{"C", "D", "E", "F"};
        }

        // 随机源MAC和目的MAC（从可用的主机中选择）
        String sourceMAC = availableMACs[RANDOM.nextInt(availableMACs.length)];
        String destMAC = availableMACs[RANDOM.nextInt(availableMACs.length)];

        // 生成随机数字数据 (1-1000)
        int randomNumber = RANDOM.nextInt(1000) + 1;
        String randomData = String.valueOf(randomNumber);

        // 格式：网桥名称:源MAC->目的MAC:随机数据
        return bridgeName + ":" + sourceMAC + "->" + destMAC + ":" + randomData;
    }
}