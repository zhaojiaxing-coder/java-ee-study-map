package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

class Segment {
    private final DatagramSocket socket;
    private final InetSocketAddress bindAddr;
    private final InetSocketAddress[] toAdd;
    private final Thread thread;

    public Segment(InetSocketAddress bindAddr, InetSocketAddress[] toAdd) {
        try {
            this.bindAddr = bindAddr;
            this.toAdd = toAdd;
            this.socket = new DatagramSocket(bindAddr);
            this.thread = new Thread(this::run);
            this.thread.start();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void run() {
        byte[] buffer = new byte[1024];
        while (!Thread.currentThread().isInterrupted()) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                processFrame(packet.getData(), packet.getLength(), 
                    new InetSocketAddress(
                        packet.getAddress(), 
                        packet.getPort()
                    )
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void processFrame(byte[] frame, int length, InetSocketAddress senderAddr) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(8 + length - 8);
        byteBuffer.put(frame, 0, 4); // 源和目标名称
        byteBuffer.putInt(bindAddr.getPort()); // 网段端口
        byteBuffer.put(frame, 8, length - 8); // 剩余数据
        byte[] newFrame = byteBuffer.array();

        // 转发到其他地址（排除发送者）
        for (InetSocketAddress addr : toAdd) {
            if (!addr.equals(senderAddr)) {
                try {
                    TimeUnit.MILLISECONDS.sleep(750); // 0.75秒延迟
                    DatagramPacket packet = new DatagramPacket(
                        newFrame, 
                        newFrame.length, 
                        addr
                    );
                    socket.send(packet);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}