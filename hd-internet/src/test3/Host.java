package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.List;

class Host {
    private final String name;
    private final InetSocketAddress selfAddr;
    private final List<InetSocketAddress> bridgeAddrs; // 支持多个网桥（共享网段用）
    private final DatagramSocket socket;

    // 构造函数：接受多个网桥地址
    public Host(String name, InetSocketAddress selfAddr, List<InetSocketAddress> bridgeAddrs) {
        this.name = name;
        this.selfAddr = selfAddr;
        this.bridgeAddrs = bridgeAddrs;
        try {
            this.socket = new DatagramSocket(selfAddr);
        } catch (Exception e) {
            throw new RuntimeException(name + "初始化失败：" + e.getMessage());
        }
    }

    // 向所有连接的网桥发送帧（模拟网段内广播）
    public void sendFrame(String targetName) {
        ByteBuffer frameBuffer = ByteBuffer.allocate(4 + 10);
        frameBuffer.put(padString(name, 2).getBytes());
        frameBuffer.put(padString(targetName.toUpperCase().trim(), 2).getBytes());
        frameBuffer.put("test-data".getBytes());
        byte[] frame = frameBuffer.array();

        // 向所有关联的网桥发送（共享网段主机发给多个网桥）
        for (InetSocketAddress bridgeAddr : bridgeAddrs) {
            try {
                DatagramPacket packet = new DatagramPacket(frame, frame.length, bridgeAddr);
                socket.send(packet);
            } catch (Exception e) {
                System.err.println(name + "发送到网桥" + bridgeAddr.getPort() + "失败：" + e.getMessage());
            }
        }
    }

    private String padString(String s, int length) {
        if (s.length() >= length) return s.substring(0, length);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length) sb.append(' ');
        return sb.toString();
    }

    public String getName() { return name; }
}