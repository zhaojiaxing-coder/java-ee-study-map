package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** 网桥类，实现自学习和转发逻辑 */
class Bridge {
    private final String name; // 网桥名称（B1/B2）
    private final DatagramSocket socket; // 网桥通信端口
    private final InetSocketAddress selfAddr; // 网桥地址
    private final Map<Integer, Segment> portToSegment; // 端口→网段映射（物理接口绑定）
    private final Map<Segment, List<InetSocketAddress>> segmentDevices; // 网段→设备列表（管理的设备）
    private final Map<String, ForwardEntry> forwardTable = new HashMap<>(); // 转发表（主机→网段+时间）
    private final List<InetSocketAddress> allBridgeAddrs; // 所有网桥地址（用于跨网桥转发判断）
    private static final long TIMEOUT = 3600 * 1000; // 转发表记录超时时间（1小时）
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");

    public Bridge(String name, InetSocketAddress selfAddr,
                  Map<Integer, Segment> portToSegment,
                  Map<Segment, List<InetSocketAddress>> segmentDevices,
                  List<InetSocketAddress> allBridgeAddrs) {
        this.name = name;
        this.selfAddr = selfAddr;
        this.portToSegment = portToSegment;
        this.segmentDevices = segmentDevices;
        this.allBridgeAddrs = allBridgeAddrs;

        // 初始化时打印管理网段，确认配置正确
        List<String> managedSegs = segmentDevices.keySet().stream()
                .map(Segment::getId)
                .collect(Collectors.toList());
        System.out.println("网桥" + name + "启动，管理网段：" + managedSegs);

        try {
            this.socket = new DatagramSocket(selfAddr);
            new Thread(this::listenAndProcess).start(); // 启动监听线程
        } catch (Exception e) {
            throw new RuntimeException("网桥" + name + "初始化失败：" + e.getMessage());
        }
    }

    /** 持续监听并处理收到的帧 */
    private void listenAndProcess() {
        byte[] buffer = new byte[1024];
        while (!Thread.currentThread().isInterrupted()) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet); // 阻塞等待接收帧
                processFrame(packet.getData(), packet.getLength(), packet.getSocketAddress());
            } catch (Exception e) {
                System.err.println("网桥" + name + "处理错误：" + e.getMessage());
            }
        }
    }

    /** 处理收到的帧（核心逻辑） */
    private void processFrame(byte[] frame, int length, Object senderAddr) {
        InetSocketAddress sender = (InetSocketAddress) senderAddr;

        // 1. 过滤自身转发的帧（避免循环处理）
        if (sender.equals(selfAddr)) {
            System.out.println("\n网桥" + name + "忽略自身发送的帧（端口：" + sender.getPort() + "）");
            return;
        }

        // 2. 过滤非管理网段的帧（只处理自己负责的网段）
        if (!isSenderInManagedSegment(sender)) {
            System.out.println("\n网桥" + name + "收到非管理网段的帧（发送方端口：" + sender.getPort() + "），丢弃");
            return;
        }

        synchronized (this) { // 确保转发表读写同步
            cleanExpiredEntries(); // 清理过期记录

            // 解析帧中的源主机和目标主机
            String sourceHost = new String(frame, 0, 2).trim().toUpperCase();
            String targetHost = new String(frame, 2, 2).trim().toUpperCase();
            System.out.println("\n=== 网桥" + name + "处理帧 ===");
            System.out.println("帧内容：" + sourceHost + "→" + targetHost);
            System.out.println("发送方端口：" + sender.getPort());

            // 3. 确定输入端口和网段（帧从哪个端口/网段进入）
            int inputPort = getInputPort(sender);
            if (inputPort == -1) {
                System.out.println("无法确定输入端口，丢弃帧");
                return;
            }
            Segment inputSegment = portToSegment.get(inputPort);
            if (inputSegment == null) {
                System.out.println("端口" + inputPort + "未绑定网段，丢弃帧");
                return;
            }
            System.out.println("输入端口：" + inputPort + "，输入网段：" + inputSegment.getId());

            // 4. 自学习：记录源主机所在网段（仅管理网段）
            if (segmentDevices.containsKey(inputSegment)) {
                updateForwardTable(sourceHost, inputSegment);
            } else {
                System.out.println("输入网段" + inputSegment.getId() + "非管理网段，不学习");
            }

            // 5. 转发帧（基于转发表决策）
            forwardFrame(frame, targetHost, inputSegment);

            // 6. 显示当前转发表
            System.out.println("\n=== 网桥" + name + "当前转发表 ===");
            showForwardTable();
        }
    }

    /** 校验发送方是否在当前网桥的管理网段内 */
    private boolean isSenderInManagedSegment(InetSocketAddress sender) {
        int senderPort = sender.getPort();
        // 检查发送方端口是否属于任何管理网段的设备
        for (List<InetSocketAddress> devices : segmentDevices.values()) {
            for (InetSocketAddress addr : devices) {
                if (addr.getPort() == senderPort) {
                    return true;
                }
            }
        }
        return false;
    }

    /** 确定帧从哪个端口进入（根据发送方端口反向查找） */
    private int getInputPort(InetSocketAddress senderAddr) {
        int senderPort = senderAddr.getPort();
        // 遍历所有管理网段的设备，找到发送方所属网段
        for (Map.Entry<Segment, List<InetSocketAddress>> segEntry : segmentDevices.entrySet()) {
            Segment seg = segEntry.getKey();
            for (InetSocketAddress addr : segEntry.getValue()) {
                if (addr.getPort() == senderPort) {
                    // 查找该网段绑定的端口
                    for (Map.Entry<Integer, Segment> portEntry : portToSegment.entrySet()) {
                        if (portEntry.getValue().equals(seg)) {
                            System.out.println("发送方端口" + senderPort + "属于网段" + seg.getId() + "，对应输入端口" + portEntry.getKey());
                            return portEntry.getKey();
                        }
                    }
                }
            }
        }
        return -1;
    }

    /** 更新转发表（仅记录管理网段的主机） */
    private void updateForwardTable(String host, Segment segment) {
        if (host.isEmpty() || segment == null) {
            System.out.println("无效主机或网段，不更新转发表");
            return;
        }
        // 强制校验：仅允许记录管理网段的主机
        if (!segmentDevices.containsKey(segment)) {
            System.out.println("拒绝记录：网段" + segment.getId() + "非" + name + "管理");
            return;
        }
        // 覆盖旧记录（确保最新位置）
        forwardTable.put(host, new ForwardEntry(segment, new Date()));
        System.out.println("转发表更新：" + host + "→" + segment.getId() + "（时间：" + TIME_FORMAT.format(new Date()) + "）");
    }

    /** 转发帧（严格限制在管理网段内） */
    private void forwardFrame(byte[] frame, String targetHost, Segment inputSegment) {
        ForwardEntry targetEntry = forwardTable.get(targetHost);
        List<String> managedSegs = segmentDevices.keySet().stream()
                .map(Segment::getId)
                .collect(Collectors.toList());
        System.out.println("\n=== 转发决策 ===");
        System.out.println("管理网段：" + managedSegs + "，输入网段：" + inputSegment.getId());

        if (targetEntry == null) {
            // 目标未在转发表中：广播到所有非输入管理网段
            System.out.println("目标" + targetHost + "未在转发表中，广播到非输入网段");
            for (Segment s : segmentDevices.keySet()) {
                if (s.equals(inputSegment)) {
                    System.out.println("跳过输入网段：" + s.getId());
                    continue;
                }
                // 向该网段的所有设备发送（除自身）
                List<InetSocketAddress> devices = segmentDevices.get(s);
                for (InetSocketAddress addr : devices) {
                    if (!addr.equals(selfAddr)) {
                        sendFrame(frame, addr);
                    }
                }
                System.out.println("已向网段" + s.getId() + "广播（设备数：" + devices.size() + "）");
            }
            return;
        }

        // 目标在转发表中：根据目标网段决策
        Segment targetSegment = targetEntry.segment;
        System.out.println("目标" + targetHost + "在转发表中，所在网段：" + targetSegment.getId());

        if (targetSegment.equals(inputSegment)) {
            System.out.println("目标与源在同一网段（" + inputSegment.getId() + "），不转发");
            return;
        }

        if (segmentDevices.containsKey(targetSegment)) {
            // 目标网段在管理范围内：直接转发
            System.out.println("目标网段" + targetSegment.getId() + "在管理范围内，直接转发");
            List<InetSocketAddress> devices = segmentDevices.get(targetSegment);
            for (InetSocketAddress addr : devices) {
                if (!addr.equals(selfAddr)) {
                    sendFrame(frame, addr);
                }
            }
            return;
        }

        // 目标网段不在管理范围：广播到非输入网段（跨网桥转发）
        System.out.println("目标网段" + targetSegment.getId() + "不在管理范围，广播到非输入网段");
        for (Segment s : segmentDevices.keySet()) {
            if (s.equals(inputSegment)) continue;
            List<InetSocketAddress> devices = segmentDevices.get(s);
            for (InetSocketAddress addr : devices) {
                if (!addr.equals(selfAddr)) {
                    sendFrame(frame, addr);
                }
            }
            System.out.println("已向网段" + s.getId() + "广播（跨网桥转发）");
        }
    }

    /** 实际发送帧到目标地址 */
    private void sendFrame(byte[] frame, InetSocketAddress targetAddr) {
        try {
            socket.send(new DatagramPacket(frame, frame.length, targetAddr));
        } catch (Exception e) {
            System.err.println("网桥" + name + "发送到端口" + targetAddr.getPort() + "失败：" + e.getMessage());
        }
    }

    /** 显示当前转发表 */
    public void showForwardTable() {
        synchronized (this) {
            cleanExpiredEntries();

            if (forwardTable.isEmpty()) {
                System.out.println("转发表为空");
                return;
            }

            // 格式化输出转发表
            System.out.println("+--------+--------+----------------+");
            System.out.println("| 主机名 | 网段   | 最后更新时间   |");
            System.out.println("+--------+--------+----------------+");
            for (Map.Entry<String, ForwardEntry> entry : forwardTable.entrySet()) {
                System.out.printf("| %-6s | %-6s | %-14s |%n",
                        entry.getKey(),
                        entry.getValue().segment.getId(),
                        TIME_FORMAT.format(entry.getValue().updateTime)
                );
            }
            System.out.println("+--------+--------+----------------+");
        }
    }

    /** 清理过期的转发表记录 */
    private void cleanExpiredEntries() {
        long now = System.currentTimeMillis();
        forwardTable.entrySet().removeIf(
                entry -> now - entry.getValue().updateTime.getTime() > TIMEOUT
        );
    }

    // 内部类：转发表条目（包含网段和更新时间）
    private static class ForwardEntry {
        Segment segment;
        Date updateTime;

        ForwardEntry(Segment segment, Date updateTime) {
            this.segment = segment;
            this.updateTime = updateTime;
        }
    }
}