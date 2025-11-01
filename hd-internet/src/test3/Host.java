package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

class Host {
    private final String name;
    private final int[] toPort;
    private final InetSocketAddress bindAddr;
    private final InetSocketAddress toAdd;
    private final DatagramSocket socket;

    public Host(String name, int[] toPort, InetSocketAddress bindAddr, InetSocketAddress toAdd) {
        try {
            this.name = name;
            this.toPort = toPort;
            this.bindAddr = bindAddr;
            this.toAdd = toAdd;
            this.socket = new DatagramSocket(bindAddr);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void sendInfo(String aimName) {
        String data = "11";
        int dataLen = data.getBytes().length;

        // 构建帧
        ByteBuffer byteBuffer = ByteBuffer.allocate(4 + 4 + 1 + dataLen);
        // 源主机名（2字节）
        byteBuffer.put(padString(name, 2).getBytes());
        // 目标主机名（2字节）
        byteBuffer.put(padString(aimName, 2).getBytes());
        // 源端口（4字节，大端序）
        byteBuffer.putInt(bindAddr.getPort());
        // 数据长度（1字节）
        byteBuffer.put((byte) dataLen);
        // 数据
        byteBuffer.put(data.getBytes());

        // 发送数据
        try {
            DatagramPacket packet = new DatagramPacket(
                byteBuffer.array(), 
                byteBuffer.array().length, 
                toAdd
            );
            socket.send(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 确保字符串长度为2（不足补空格，超过截断）
    private String padString(String s, int length) {
        if (s.length() >= length) {
            return s.substring(0, length);
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public int[] getToPort() {
        return toPort;
    }
}