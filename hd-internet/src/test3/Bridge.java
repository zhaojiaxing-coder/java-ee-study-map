package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.*;

class Bridge {
    private final DatagramSocket socket;
    private final InetSocketAddress selfAddr;
    // 端口映射：键为端口号，值为该端口连接的所有设备地址（支持多设备）
    private final Map<Integer, List<InetSocketAddress>> portMap;
    private final List<ForwardEntry> forwardTable = new ArrayList<>();
    private static final long TIMEOUT = 30 * 1000; // 30秒超时
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");

    // 构造函数：接受支持多设备的端口映射
    public Bridge(InetSocketAddress selfAddr, Map<Integer, List<InetSocketAddress>> portMap) {
        this.selfAddr = selfAddr;
        this.portMap = portMap;
        try {
            this.socket = new DatagramSocket(selfAddr);
            new Thread(this::listenAndProcess).start(); // 启动监听线程
        } catch (Exception e) {
            throw new RuntimeException("网桥" + selfAddr + "初始化失败：" + e.getMessage());
        }
    }

    /**
     * 监听并处理收到的帧
     */
    private void listenAndProcess() {
        byte[] buffer = new byte[1024];
        while (!Thread.currentThread().isInterrupted()) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet); // 阻塞接收帧
                processFrame(packet.getData(), packet.getLength(), packet.getSocketAddress());
            } catch (Exception e) {
                System.err.println("网桥" + selfAddr.getPort() + "处理错误：" + e.getMessage());
            }
        }
    }

    /**
     * 处理帧：解析、学习、转发
     */
    private void processFrame(byte[] frame, int length, Object senderAddr) {
        // 使用同步块确保整个处理过程的原子性
        synchronized (this) {
            cleanExpiredEntries(); // 先清理超时条目

            // 解析帧：源主机名（0-2字节）、目标主机名（2-4字节）
            String sourceHost = new String(frame, 0, 2).trim();
            String targetHost = new String(frame, 2, 2).trim();
            System.out.println("\n网桥" + selfAddr.getPort() + "收到帧：" + sourceHost + "→" + targetHost);

            // 确定帧进入的端口（支持多设备）
            int inputPort = getInputPort((InetSocketAddress) senderAddr);
            if (inputPort == -1) {
                System.out.println("未知输入端口，丢弃帧");
                return;
            }
            System.out.println("帧从端口" + (50000 + inputPort) + "进入");

            // 自学习：更新转发表（去重）
            updateForwardTable(sourceHost, inputPort);

            // 转发帧
            forwardFrame(frame, targetHost, inputPort);

            // 显示当前转发表快照
            System.out.println("\n=== 网桥" + selfAddr.getPort() + "当前转发表快照 ===");
            showForwardTable();
        }
    }

    /**
     * 查找帧的输入端口（适配多设备：检查端口下的所有地址）
     */
    private int getInputPort(InetSocketAddress senderAddr) {
        int senderPort = senderAddr.getPort(); // 发送方的端口号（唯一标识）
        for (Map.Entry<Integer, List<InetSocketAddress>> entry : portMap.entrySet()) {
            // 遍历该端口下的所有设备地址
            for (InetSocketAddress addr : entry.getValue()) {
                if (addr.getPort() == senderPort) {
                    return entry.getKey(); // 匹配到端口号，返回接口号
                }
            }
        }
        return -1; // 未找到对应端口
    }

    /**
     * 更新转发表（确保同一主机只保留一条最新记录）
     */
    private void updateForwardTable(String host, int port) {
        // 验证端口是否有效（不是-1）
        if (port == -1) {
            System.out.println("无效端口，不更新转发表");
            return;
        }
        
        // 标准化主机名（转为大写）
        String normalizedHost = host.toUpperCase().trim();
        
        // 使用同步块防止并发问题
        synchronized (forwardTable) {
            // 先移除所有相同主机的旧条目
            Iterator<ForwardEntry> iterator = forwardTable.iterator();
            while (iterator.hasNext()) {
                ForwardEntry entry = iterator.next();
                if (entry.host.equalsIgnoreCase(normalizedHost)) {
                    iterator.remove();
                }
            }
            // 添加新条目（刷新时间）
            ForwardEntry newEntry = new ForwardEntry(normalizedHost, port, new Date());
            forwardTable.add(newEntry);
        }
        System.out.println("转发表更新：" + normalizedHost + "→端口" + (50000 + port));
    }

    /**
     * 转发帧（核心逻辑）
     */
    private void forwardFrame(byte[] frame, String targetHost, int inputPort) {
        int outputPort = findOutputPort(targetHost);

        if (outputPort == -1) {
            // 目标未知：广播到所有非输入端口的所有设备
            broadcastFrame(frame, inputPort);
        } else if (outputPort != inputPort) {
            // 目标已知且不在输入端口：定向转发到目标端口的所有设备
            List<InetSocketAddress> targetAddrs = portMap.get(outputPort);
            for (InetSocketAddress addr : targetAddrs) {
                sendFrame(frame, addr);
            }
            System.out.println("向端口" + (50000 + outputPort) + "定向转发到" + targetHost);
        } else {
            // 目标在输入端口：丢弃（不广播）
            System.out.println("目标" + targetHost + "在输入端口" + (50000 + inputPort) + "，丢弃帧（不广播）");
        }
    }

    /**
     * 查找目标主机对应的输出端口
     */
    private int findOutputPort(String targetHost) {
        // 标准化主机名（转为大写）
        String normalizedTarget = targetHost.toUpperCase().trim();
        
        // 使用同步块防止并发问题
        synchronized (forwardTable) {
            for (ForwardEntry entry : forwardTable) {
                if (entry.host.equalsIgnoreCase(normalizedTarget)) {
                    return entry.port;
                }
            }
        }
        return -1; // 未找到
    }

    /**
     * 广播帧：向所有非输入端口的所有设备发送
     */
    private void broadcastFrame(byte[] frame, int excludePort) {
        for (Map.Entry<Integer, List<InetSocketAddress>> entry : portMap.entrySet()) {
            int port = entry.getKey();
            if (port != excludePort) { // 跳过输入端口
                List<InetSocketAddress> deviceAddrs = entry.getValue();
                for (InetSocketAddress addr : deviceAddrs) {
                    sendFrame(frame, addr); // 向该端口下的所有设备广播
                }
                System.out.println("向端口" + (50000 + port) + "的所有设备广播帧");
            }
        }
    }

    /**
     * 发送帧到指定地址
     */
    private void sendFrame(byte[] frame, InetSocketAddress targetAddr) {
        try {
            DatagramPacket packet = new DatagramPacket(frame, frame.length, targetAddr);
            socket.send(packet);
        } catch (Exception e) {
            System.err.println("发送到" + targetAddr.getPort() + "失败：" + e.getMessage());
        }
    }

    /**
     * 根据bridge端口获取segment端口
     */
    private int getSegmentPort(int bridgePort) {
        // 根据项目规范，应该显示segment端口号（如50001）而不是bridge端口号（如1）
        // segment端口 = 50000 + bridge端口
        return 50000 + bridgePort;
    }

    /**
     * 显示转发表（表格格式）
     */
    public void showForwardTable() {
        // 使用同步块防止并发问题
        synchronized (forwardTable) {
            // 先清理过期条目
            cleanExpiredEntries();
            
            // 去重：只保留每个主机的最新条目
            Map<String, ForwardEntry> uniqueEntries = new LinkedHashMap<>();
            for (ForwardEntry entry : forwardTable) {
                String host = entry.host.toUpperCase();
                if (!uniqueEntries.containsKey(host) || 
                    entry.updateTime.after(uniqueEntries.get(host).updateTime)) {
                    uniqueEntries.put(host, entry);
                }
            }
            
            // 清空并重新填充转发表
            forwardTable.clear();
            forwardTable.addAll(uniqueEntries.values());
            
            if (forwardTable.isEmpty()) {
                System.out.println("转发表为空");
                return;
            }
            
            // 确保只输出一次表头
            System.out.println("+--------+------+----------------+");
            System.out.println("| 主机名 | 端口 | 最后更新时间   |");
            System.out.println("+--------+------+----------------+");
            
            // 输出条目，确保不重复
            for (ForwardEntry entry : forwardTable) {
                // 显示segment端口号而不是bridge端口号
                int segmentPort = getSegmentPort(entry.port);
                System.out.printf("| %-6s | %-4d | %-14s |%n",
                        entry.host,
                        segmentPort,
                        TIME_FORMAT.format(entry.updateTime)
                );
            }
            System.out.println("+--------+------+----------------+");
        }
    }

    /**
     * 清理超时的转发表条目
     */
    private void cleanExpiredEntries() {
        long now = System.currentTimeMillis();
        // 使用同步块防止并发问题
        synchronized (forwardTable) {
            forwardTable.removeIf(entry -> now - entry.updateTime.getTime() > TIMEOUT);
        }
    }

    /**
     * 获取网桥绑定的地址
     */
    public InetSocketAddress getBindAddress() {
        return selfAddr;
    }

    /**
     * 转发表条目内部类
     */
    private static class ForwardEntry {
        String host; // 主机名
        int port;    // 端口号
        Date updateTime; // 最后更新时间

        ForwardEntry(String host, int port, Date updateTime) {
            this.host = host;
            this.port = port;
            this.updateTime = updateTime;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ForwardEntry that = (ForwardEntry) o;
            return port == that.port && 
                   host.equalsIgnoreCase(that.host);
        }
        
        @Override
        public int hashCode() {
            return host.toUpperCase().hashCode() * 31 + port;
        }
    }
}