package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.*;

class Bridge {
    private final String name;
    private final DatagramSocket socket;
    private final InetSocketAddress selfAddr;
    private final Map<Integer, Segment> portToSegment;
    private final Map<Segment, List<InetSocketAddress>> segmentDevices;
    private final Map<String, ForwardEntry> forwardTable = new HashMap<>();
    private static final long TIMEOUT = 30 * 1000;
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");

    public Bridge(String name, InetSocketAddress selfAddr,
                  Map<Integer, Segment> portToSegment,
                  Map<Segment, List<InetSocketAddress>> segmentDevices) {
        this.name = name;
        this.selfAddr = selfAddr;
        this.portToSegment = portToSegment;
        this.segmentDevices = segmentDevices;
        try {
            this.socket = new DatagramSocket(selfAddr);
            new Thread(this::listenAndProcess).start();
        } catch (Exception e) {
            throw new RuntimeException("网桥" + name + "初始化失败：" + e.getMessage());
        }
    }

    private void listenAndProcess() {
        byte[] buffer = new byte[1024];
        while (!Thread.currentThread().isInterrupted()) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                processFrame(packet.getData(), packet.getLength(), packet.getSocketAddress());
            } catch (Exception e) {
                System.err.println("网桥" + name + "处理错误：" + e.getMessage());
            }
        }
    }

    private void processFrame(byte[] frame, int length, Object senderAddr) {
        synchronized (this) {
            cleanExpiredEntries();

            String sourceHost = new String(frame, 0, 2).trim().toUpperCase();
            String targetHost = new String(frame, 2, 2).trim().toUpperCase();
            System.out.println("\n网桥" + name + "收到帧：" + sourceHost + "→" + targetHost);

            int inputPort = getInputPort((InetSocketAddress) senderAddr);
            if (inputPort == -1) {
                System.out.println("未知输入端口，丢弃帧");
                return;
            }
            Segment inputSegment = portToSegment.get(inputPort);
            if (inputSegment == null) {
                System.out.println("端口" + inputPort + "未绑定网段，丢弃帧");
                return;
            }
            System.out.println("帧从端口" + inputPort + "（网段" + inputSegment.getId() + "）进入");

            updateForwardTable(sourceHost, inputSegment);
            forwardFrame(frame, targetHost, inputSegment);

            System.out.println("\n=== 网桥" + name + "当前转发表快照 ===");
            showForwardTable();
        }
    }

    private int getInputPort(InetSocketAddress senderAddr) {
        int senderPort = senderAddr.getPort();
        for (Map.Entry<Segment, List<InetSocketAddress>> segEntry : segmentDevices.entrySet()) {
            for (InetSocketAddress addr : segEntry.getValue()) {
                if (addr.getPort() == senderPort) {
                    for (Map.Entry<Integer, Segment> portEntry : portToSegment.entrySet()) {
                        if (portEntry.getValue() == segEntry.getKey()) {
                            return portEntry.getKey();
                        }
                    }
                }
            }
        }
        return -1;
    }

    private void updateForwardTable(String host, Segment segment) {
        if (host.isEmpty() || segment == null) {
            System.out.println("无效主机或网段，不更新转发表");
            return;
        }
        forwardTable.put(host, new ForwardEntry(segment, new Date()));
        System.out.println("转发表更新：" + host + "→网段" + segment.getId());
    }

    // 仅修改forwardFrame方法，其他代码不变
    private void forwardFrame(byte[] frame, String targetHost, Segment inputSegment) {
        Segment targetSegment = Segment.getByHost(targetHost);
        if (targetSegment == null) {
            System.out.println("目标主机" + targetHost + "不存在，丢弃帧");
            return;
        }

        // 目标在输入网段：不转发
        if (targetSegment == inputSegment) {
            System.out.println("目标" + targetHost + "在输入网段" + inputSegment.getId() + "，不转发");
            return;
        }

        // 情况1：目标网段在当前网桥的管理范围内→直接转发到目标网段
        if (segmentDevices.containsKey(targetSegment)) {
            List<InetSocketAddress> targetDevices = segmentDevices.get(targetSegment);
            for (InetSocketAddress addr : targetDevices) {
                if (!addr.equals(selfAddr)) {
                    sendFrame(frame, addr);
                }
            }
            System.out.println("向网段" + targetSegment.getId() + "转发帧（目标网段已知）");
            return;
        }

        // 情况2：目标网段不在当前网桥的管理范围内→广播到所有非输入网段（关键修复）
        // （确保共享网段被包含，让其他网桥接收并转发）
        System.out.println("目标网段" + targetSegment.getId() + "不在当前网桥管理范围内，广播到所有非输入网段");
        for (Segment s : segmentDevices.keySet()) {
            if (s != inputSegment) { // 排除输入网段
                List<InetSocketAddress> devices = segmentDevices.get(s);
                for (InetSocketAddress addr : devices) {
                    if (!addr.equals(selfAddr)) {
                        sendFrame(frame, addr);
                    }
                }
                System.out.println("向网段" + s.getId() + "广播帧（目标网段未知）");
            }
        }
    }

    private void sendFrame(byte[] frame, InetSocketAddress targetAddr) {
        try {
            DatagramPacket packet = new DatagramPacket(frame, frame.length, targetAddr);
            socket.send(packet);
        } catch (Exception e) {
            System.err.println("网桥" + name + "发送失败：" + e.getMessage());
        }
    }

    public void showForwardTable() {
        synchronized (forwardTable) {
            cleanExpiredEntries();

            if (forwardTable.isEmpty()) {
                System.out.println("转发表为空");
                return;
            }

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

    private void cleanExpiredEntries() {
        long now = System.currentTimeMillis();
        forwardTable.entrySet().removeIf(
                entry -> now - entry.getValue().updateTime.getTime() > TIMEOUT
        );
    }

    public InetSocketAddress getBindAddress() {
        return selfAddr;
    }

    private static class ForwardEntry {
        Segment segment;
        Date updateTime;

        ForwardEntry(Segment segment, Date updateTime) {
            this.segment = segment;
            this.updateTime = updateTime;
        }
    }
}