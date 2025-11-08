
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class Bridge {
    // 两个网桥的转发表
    private static Map<String, String[]> bridge1Table = new HashMap<>();
    private static Map<String, String[]> bridge2Table = new HashMap<>();

    // 网桥1的端口主机映射
    private static final Map<String, String> bridge1PortHosts = new HashMap<>();
    // 网桥2的端口主机映射
    private static final Map<String, String> bridge2PortHosts = new HashMap<>();

    private static final Random RANDOM = new Random();

    static {
        // 初始化网桥1的端口主机映射
        bridge1PortHosts.put("A", "1");
        bridge1PortHosts.put("B", "1");
        bridge1PortHosts.put("C", "2");
        bridge1PortHosts.put("D", "2");
        bridge1PortHosts.put("G", "3");
        bridge1PortHosts.put("H", "4");

        // 初始化网桥2的端口主机映射
        bridge2PortHosts.put("C", "1");
        bridge2PortHosts.put("D", "1");
        bridge2PortHosts.put("E", "2");
        bridge2PortHosts.put("F", "2");
    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("多网桥服务器启动成功，端口：1234");
            System.out.println("网桥配置: Bridge1(4端口), Bridge2(2端口)");
            System.out.println("网桥1端口映射: A,B->1; C,D->2; G->3; H->4");
            System.out.println("网桥2端口映射: C,D->1; E,F->2");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("客户端连接: " + clientSocket.getInetAddress());

                // 为每个客户端创建新线程
                new ClientHandler(clientSocket).start();
            }
        } catch (IOException e) {
            System.err.println("服务器启动失败: " + e.getMessage());
        }
    }

    // 客户端处理线程
    private static class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println("收到消息: " + message);
                    processFrame(message, out);
                    printForwardingTables();
                }
            } catch (IOException e) {
                System.err.println("客户端处理异常: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 处理数据帧
    private static void processFrame(String frame, PrintWriter out) {
        try {
            // 解析帧格式：网桥名称:源MAC->目的MAC:随机数字
            String[] bridgeParts = frame.split(":", 2);
            if (bridgeParts.length != 2) {
                out.println("错误：帧格式不正确");
                return;
            }

            String bridgeName = bridgeParts[0];
            String frameContent = bridgeParts[1];

            String[] parts = frameContent.split("->", 2);
            if (parts.length != 2) {
                out.println("错误：帧内容格式不正确");
                return;
            }

            String sourceMAC = parts[0];
            String[] restParts = parts[1].split(":", 2);
            if (restParts.length != 2) {
                out.println("错误：帧内容格式不正确");
                return;
            }

            String destMAC = restParts[0];
            String randomData = restParts[1]; // 随机数字内容

            // 根据主机MAC获取端口号
            String port = getPortByHost(bridgeName, sourceMAC);
            if (port == null) {
                out.println("错误：未知主机MAC " + sourceMAC + " 在网桥 " + bridgeName);
                return;
            }

            // 选择对应的网桥转发表
            Map<String, String[]> currentTable;
            Map<String, String> currentPortHosts;
            if ("Bridge1".equals(bridgeName)) {
                currentTable = bridge1Table;
                currentPortHosts = bridge1PortHosts;
            } else if ("Bridge2".equals(bridgeName)) {
                currentTable = bridge2Table;
                currentPortHosts = bridge2PortHosts;
            } else {
                out.println("错误：未知网桥 " + bridgeName);
                return;
            }

            // 1. 自学习：更新转发表
            learn(currentTable, bridgeName, sourceMAC, port);

            // 2. 检查是否丢弃（同一端口）
            if (shouldDiscard(currentTable, currentPortHosts, sourceMAC, destMAC, port)) {
                System.out.printf("[%s] 丢弃帧：源%s和目的%s在同一端口%s，数据：%s\n",
                        bridgeName, sourceMAC, destMAC, port, randomData);
                out.println("丢弃：源和目的在同一端口，数据：" + randomData);
                return;
            }

            // 3. 转发决策
            forwardFrame(currentTable, currentPortHosts, bridgeName, sourceMAC, destMAC, port, randomData, out);

        } catch (Exception e) {
            out.println("错误：处理帧时发生异常 - " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 根据主机MAC获取端口号
    private static String getPortByHost(String bridgeName, String hostMAC) {
        if ("Bridge1".equals(bridgeName)) {
            return bridge1PortHosts.get(hostMAC);
        } else if ("Bridge2".equals(bridgeName)) {
            return bridge2PortHosts.get(hostMAC);
        }
        return null;
    }

    // 自学习机制
    private static void learn(Map<String, String[]> table, String bridgeName,
                              String macAddress, String port) {
        String timestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());
        table.put(macAddress, new String[]{port, timestamp});
        System.out.printf("[%s] 自学习：MAC %s -> 端口 %s\n", bridgeName, macAddress, port);
    }

    // 检查是否丢弃帧
    private static boolean shouldDiscard(Map<String, String[]> table, Map<String, String> portHosts,
                                         String sourceMAC, String destMAC, String port) {
        // 如果目的MAC在转发表中且与源端口相同，则丢弃
        if (table.containsKey(destMAC)) {
            String destPort = table.get(destMAC)[0];
            return destPort.equals(port);
        }

        // 如果目的MAC在端口映射中且与源端口相同，则丢弃
        String destPort = portHosts.get(destMAC);
        return destPort != null && destPort.equals(port);
    }

    // 转发帧
    private static void forwardFrame(Map<String, String[]> table, Map<String, String> portHosts,
                                     String bridgeName, String sourceMAC, String destMAC, String port,
                                     String data, PrintWriter out) {
        if (table.containsKey(destMAC)) {
            String targetPort = table.get(destMAC)[0];

            if (!targetPort.equals(port)) {
                // 已知目的MAC且不在同一端口，转发
                System.out.printf("[%s] 转发：端口%s->端口%s，数据：%s\n",
                        bridgeName, port, targetPort, data);
                out.println("转发：端口" + port + "->端口" + targetPort + "，数据：" + data);
            } else {
                // 目的MAC与源端口相同，不转发
                System.out.printf("[%s] 不转发：目的%s与源端口%s相同，数据：%s\n",
                        bridgeName, destMAC, port, data);
                out.println("不转发：目的与源端口相同，数据：" + data);
            }
        } else {
            // 检查目的MAC是否在端口映射中
            String targetPort = portHosts.get(destMAC);
            if (targetPort != null) {
                if (!targetPort.equals(port)) {
                    // 目的MAC在端口映射中且不在同一端口，转发
                    System.out.printf("[%s] 转发：端口%s->端口%s，数据：%s\n",
                            bridgeName, port, targetPort, data);
                    out.println("转发：端口" + port + "->端口" + targetPort + "，数据：" + data);
                } else {
                    // 目的MAC与源端口相同，不转发
                    System.out.printf("[%s] 不转发：目的%s与源端口%s相同，数据：%s\n",
                            bridgeName, destMAC, port, data);
                    out.println("不转发：目的与源端口相同，数据：" + data);
                }
            } else {
                // 未知目的MAC，广播到所有端口（除了源端口）
                System.out.printf("[%s] 广播：未知目的%s，从端口%s广播，数据：%s\n",
                        bridgeName, destMAC, port, data);
                out.println("广播：未知目的MAC，数据：" + data);
            }
        }
    }

    // 打印转发表
    private static void printForwardingTables() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("当前网桥转发表状态:");

        System.out.println("\n--- Bridge1 转发表 (" + bridge1Table.size() + " 条记录) ---");
        printTable(bridge1Table);

        System.out.println("\n--- Bridge2 转发表 (" + bridge2Table.size() + " 条记录) ---");
        printTable(bridge2Table);

        System.out.println("=".repeat(50) + "\n");
    }

    private static void printTable(Map<String, String[]> table) {
        if (table.isEmpty()) {
            System.out.println("  (空)");
        } else {
            for (Map.Entry<String, String[]> entry : table.entrySet()) {
                String mac = entry.getKey();
                String port = entry.getValue()[0];
                String time = entry.getValue()[1];
                System.out.printf("  MAC: %s -> 端口: %s (学习时间: %s)\n", mac, port, time);
            }
        }
    }
}