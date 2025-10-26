package shiyansan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class Client {
    // 源mac地址
    private static final String[] sourceMacs = {"A", "B", "C", "D", "E", "F", "G", "H"};
    // 目的mac地址（增加特殊地址"Z"用于测试）
    private static final String[] destinationMacs = {"A", "B", "C", "D", "E", "F", "G", "H", "Z"};
    // 已发送信息的集合（hashset唯一性）
    private static final Set<String> sentMessages = new HashSet<>();
    // 最大重试次数和重试延迟的时间
    private static final int MAX_RETRIES = 3;
    private static final int RETRY_DELAY = 2000; // 重试间隔，单位毫秒
    // 特殊地址测试概率（10%的消息使用特殊地址）
    private static final double TEST_PROBABILITY = 0.1;

    public static void main(String[] args) {
        Socket socket = null;
        PrintWriter output = null;
        BufferedReader serverResponse = null;
        int retries = 0;

        while (retries < MAX_RETRIES) {
            try {
                socket = new Socket("localhost", 12323);
                output = new PrintWriter(socket.getOutputStream(), true);
                serverResponse = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                System.out.println("客户端连接成功");
                break;
            } catch (IOException e) {
                retries++;
                System.err.println("连接服务器时出现异常: " + e.getMessage() +
                        "，尝试第 " + retries + " 次重试...");
                try {
                    Thread.sleep(RETRY_DELAY);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        if (retries == MAX_RETRIES) {
            System.err.println("达到最大重试次数，无法连接服务器，程序退出。");
            return;
        }

        // 创建定时任务执行器，每秒发一次信息
        Timer timer = new Timer();
        PrintWriter finalOutput = output;
        BufferedReader finalServerResponse = serverResponse;
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                String message = generateUniqueMessage(new Random());
                if (message != null) {
                    try {
                        System.out.println("发送消息: " + message);
                        finalOutput.println(message);
                        finalOutput.flush();

                        // 接收服务器响应并处理桥检测结果
                        String response = finalServerResponse.readLine();
                        if (response != null) {
                            System.out.println("服务器回复: " + response);
                            if (response.contains("没有用到已知桥")) {
                                System.out.println("====> 检测到没有用到已知桥的情况！");
                            }
                        }
                    } catch (IOException e) {
                        System.err.println("发送消息或接收响应时出现异常: " + e.getMessage());
                    }
                }
            }
        }, 0, 1000);
    }

    // 生成唯一消息（源MAC->目的MAC:内容:端口）
    private static String generateUniqueMessage(Random ran) {
        int maxAttempts = 100;
        for (int i = 0; i < maxAttempts; i++) {
            int sourceIndex = ran.nextInt(8);

            // 10%概率使用特殊地址"Z"作为目的地址
            int destinationIndex;
            if (ran.nextDouble() < TEST_PROBABILITY) {
                destinationIndex = 8; // "Z"的索引
            } else {
                destinationIndex = ran.nextInt(8); // 正常地址
            }

            String content = sourceMacs[sourceIndex] + "//" + destinationMacs[destinationIndex];
            String port = "端口" + (sourceIndex % 6);
            String message = sourceMacs[sourceIndex] + "->" + destinationMacs[destinationIndex] + ":" + content + ":" + port;

            if (!sentMessages.contains(message)) {
                sentMessages.add(message);
                return message;
            }
        }
        System.out.println("无法生成唯一消息，可能已耗尽所有组合。");
        return null;
    }
}