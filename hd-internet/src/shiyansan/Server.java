package shiyansan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.*;

// 处理客户端连接的线程类
class ClientHandler extends Thread {
    private final Socket socket;
    // 网桥1转发表，键为MAC地址，值为端口和时间的数组
    private final Map<String, String[]> bridgeTable1;
    // 网桥2转发表，键为MAC地址，值为端口和时间的数组
    private final Map<String, String[]> bridgeTable2;
    // 模拟生成树算法，记录网桥之间的连接关系，避免回路
    private static final Map<String, Set<String>> bridgeConnections = new HashMap<>();

    static {
        // 初始化连接关系，假设网桥1的接口1连接网桥2的接口1
        Set<String> bridge2Interfaces = new HashSet<>();
        bridge2Interfaces.add("1");
        bridgeConnections.put("网桥1:1", bridge2Interfaces);

        Set<String> bridge1Interfaces = new HashSet<>();
        bridge1Interfaces.add("1");
        bridgeConnections.put("网桥2:1", bridge1Interfaces);
    }

    public ClientHandler(Socket socket, Map<String, String[]> bridgeTable1, Map<String, String[]> bridgeTable2) {
        this.socket = socket;
        this.bridgeTable1 = bridgeTable1;
        this.bridgeTable2 = bridgeTable2;
    }

    @Override
    public void run() {
        try (BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
            String message;
            // 持续接收和处理客户端消息
            while ((message = input.readLine()) != null) {
                System.out.println("服务器接收到消息: " + message);
                // 解析消息格式：源MAC->目的MAC:内容:端口
                String[] macParts = message.split("->", 2);
                if (macParts.length != 2) {
                    output.println("消息格式错误：缺少 '->' 分隔符");
                    continue;
                }
                String sourceAddress = macParts[0];

                String[] contentParts = macParts[1].split(":", 2);
                if (contentParts.length != 2) {
                    output.println("消息格式错误：缺少内容或端口");
                    continue;
                }
                String destinationAddress = contentParts[0];

                String[] dataParts = contentParts[1].split(":", 2);
                if (dataParts.length != 2) {
                    output.println("消息格式错误：内容或端口格式不正确");
                    continue;
                }
                String content = dataParts[0];
                String port = dataParts[1];

                // 网桥1自学习
                learn(bridgeTable1, sourceAddress, port, "网桥1");

                // 网桥2自学习
                learn(bridgeTable2, sourceAddress, port, "网桥2");

                // 检查是否需要丢弃帧（源和目的在同一个端口）
                if (shouldDiscard(bridgeTable1, sourceAddress, destinationAddress, port)) {
                    System.out.printf("源Mac地址为%s,通过%s端口；%s与%s为同一端口下的网络, 网桥1直接丢弃信息%s\n",
                            sourceAddress, port, sourceAddress, destinationAddress, content);
                } else {
                    forwardFrame(bridgeTable1, sourceAddress, destinationAddress, port, content, "网桥1");
                }

                if (shouldDiscard(bridgeTable2, sourceAddress, destinationAddress, port)) {
                    System.out.printf("源Mac地址为%s,通过%s端口；%s与%s为同一端口下的网络, 网桥2直接丢弃信息%s\n",
                            sourceAddress, port, sourceAddress, destinationAddress, content);
                } else {
                    forwardFrame(bridgeTable2, sourceAddress, destinationAddress, port, content, "网桥2");
                }

                printForwardingTable(bridgeTable1, "网桥1");
                printForwardingTable(bridgeTable2, "网桥2");
                output.println("消息已接收: " + message);
            }
        } catch (IOException e) {
            System.err.println("服务器处理客户端消息时出现异常: " + e.getMessage());
        }
    }

    // 自学习，更新转发表，将源 MAC 地址与接收端口、当前时间戳存入网桥转发表
    private void learn(Map<String, String[]> bridgeTable, String mac, String port, String bridgeName) {
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new java.util.Date());
        bridgeTable.put(mac, new String[]{port, date});
        System.out.printf("%s 自学习：MAC %s 映射到端口 %s\n", bridgeName, mac, port);
    }

    // 检查是否需要丢弃帧，若源和目的 MAC 地址属于同一端口
    private boolean shouldDiscard(Map<String, String[]> bridgeTable, String sourceMac, String destinationMac, String port) {
        return bridgeTable.containsKey(sourceMac) && bridgeTable.get(sourceMac)[0].equals(port)
                && bridgeTable.containsKey(destinationMac) && bridgeTable.get(destinationMac)[0].equals(port);
    }

    // 转发帧（双方端口不同，转发（通过生成树检查）；相应，丢弃（避免环路））；未知：广播
    private void forwardFrame(Map<String, String[]> bridgeTable, String sourceAddress, String destinationAddress, String port, String content, String bridgeName) {
        if (bridgeTable.containsKey(destinationAddress)) {
            String targetPort = bridgeTable.get(destinationAddress)[0];
            if (!targetPort.equals(port)) {
                // 检查生成树规则，避免回路，例如网桥 1 和网桥 2 通过端口 1 相连，若双向转发会形成环路
                String currentBridgePort = bridgeName + ":" + port;
                if (bridgeConnections.get(currentBridgePort) != null && bridgeConnections.get(currentBridgePort).contains(targetPort)) {
                    System.out.println("根据生成树规则，避免回路，不转发此帧");
                    return;
                }
                // 已知目的mac且不在同一端口，转发
                System.out.printf("%s 查找到目的地址：%s,直接转发信息%s\n", bridgeName, destinationAddress, content);
            } else {
                // 目的mac与源端口相同，不转发
                System.out.printf("%s 目的地址 %s 与源端口 %s 相同，不转发信息%s\n", bridgeName, destinationAddress, port, content);
            }
        } else {
            // 未知目的mac，广播
            System.out.printf("%s 转发：地址%s通过%s接口收下了该帧, 消息为：%s\n", bridgeName, destinationAddress, port, content);
        }
    }

    // 打印网桥转发表
    public void printForwardingTable(Map<String, String[]> bridgeTable, String bridgeName) {
        System.out.println(bridgeName + " 网桥转发表");
        for (Map.Entry<String, String[]> entry : bridgeTable.entrySet()) {
            String mac = entry.getKey();
            String port = entry.getValue()[0];
            String date = entry.getValue()[1];
            System.out.printf("MAC：%s   Port：%s   Date：%s\n", mac, port, date);
        }
    }
}

public class Server {
    public static void main(String[] args) {
        // 网桥1转发表
        Map<String, String[]> bridgeTable1 = new HashMap<>();
        // 网桥2转发表
        Map<String, String[]> bridgeTable2 = new HashMap<>();
        try (ServerSocket serverSocket = new ServerSocket(12323)) {
            System.out.println("服务器启动，等待客户端连接...");
            // 为每个客户端连接创建一个新的线程
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("客户端连接成功");
                ClientHandler clientHandler = new ClientHandler(socket, bridgeTable1, bridgeTable2);
                clientHandler.start();
            }
        } catch (IOException e) {
            System.err.println("服务器启动时出现异常: " + e.getMessage());
            e.printStackTrace();
        }

        // 使用Timer实现定时检查转发表（处理老化问题）
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                long currentTime = System.currentTimeMillis();
                // 处理网桥1转发表老化
                bridgeTable1.entrySet().removeIf(entry -> {
                    long age = (currentTime - Long.parseLong(entry.getValue()[1])) / 1000;
                    if (age > 60) { // 假设60秒为老化时间
                        System.out.println("网桥1转发表中MAC " + entry.getKey() + " 已老化，移除该项");
                        return true;
                    }
                    return false;
                });
                // 处理网桥2转发表老化
                bridgeTable2.entrySet().removeIf(entry -> {
                    long age = (currentTime - Long.parseLong(entry.getValue()[1])) / 1000;
                    if (age > 60) { // 假设60秒为老化时间
                        System.out.println("网桥2转发表中MAC " + entry.getKey() + " 已老化，移除该项");
                        return true;
                    }
                    return false;
                });
            }
        }, 0, 10000); // 初始延迟0秒，之后每隔10秒执行一次
    }
}