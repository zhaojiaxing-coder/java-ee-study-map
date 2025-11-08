package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.List;

/** 模拟主机，负责发送帧到关联网桥 */
class Host {
    private final String name;
    private final InetSocketAddress selfAddr;
    private final List<InetSocketAddress> bridgeAddrs; // 主机所在网段关联的网桥
    private final DatagramSocket socket;

    public Host(String name, InetSocketAddress selfAddr, List<InetSocketAddress> bridgeAddrs) {
        this.name = name;
        this.selfAddr = selfAddr;
        this.bridgeAddrs = bridgeAddrs;
        try {
            this.socket = new DatagramSocket(selfAddr); // 绑定主机端口
        } catch (Exception e) {
            throw new RuntimeException(name + "初始化失败：" + e.getMessage());
        }
    }

    /** 发送帧到目标主机（通过关联网桥转发） */
    public void sendFrame(String targetName) {
        // 帧格式：前2字节源主机，中间2字节目标主机，后10字节数据
        ByteBuffer frameBuffer = ByteBuffer.allocate(4 + 10);
        frameBuffer.put(padString(name, 2).getBytes()); // 源主机（补全2字节）
        frameBuffer.put(padString(targetName.trim().toUpperCase(), 2).getBytes()); // 目标主机
        frameBuffer.put("data".getBytes()); // 数据部分
        byte[] frame = frameBuffer.array();

        // 发送到所有关联网桥（主机只知道所在网段的网桥）
        for (InetSocketAddress bridgeAddr : bridgeAddrs) {
            try {
                DatagramPacket packet = new DatagramPacket(frame, frame.length, bridgeAddr);
                socket.send(packet);
            } catch (Exception e) {
                System.err.println(name + "发送到网桥" + bridgeAddr.getPort() + "失败：" + e.getMessage());
            }
        }
    }

    /** 补全字符串到指定长度（确保主机名解析正确） */
    private String padString(String s, int length) {
        if (s.length() >= length) return s.substring(0, length);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length) sb.append(' ');
        return sb.toString();
    }

    public String getName() { return name; }
    public InetSocketAddress getSelfAddr() { return selfAddr; }
}