package test3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.*;

class Bridge {
    private final DatagramSocket socket;
    private final InetSocketAddress bindAddr;
    private final Map<Integer, InetSocketAddress> dicPortAdd;
    private final List<TableEntry> table = new ArrayList<>();
    private final Thread thread;

    public Bridge(InetSocketAddress bindAddr, Map<Integer, InetSocketAddress> dicPortAdd) {
        try {
            this.bindAddr = bindAddr;
            this.dicPortAdd = dicPortAdd;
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
                processFrame(packet.getData(), packet.getLength(), packet.getSocketAddress());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void processFrame(byte[] frame, int length, Object senderAddr) {
        update(); // 更新转发表（老化处理）

        // 解析帧信息
        String sourceName = new String(frame, 0, 2).trim();
        String aimName = new String(frame, 2, 2).trim();

        // 查找接收端口
        int receivePort = -1;
        byte[] revBytes = Arrays.copyOfRange(frame, 4, 8);
        int revPort = ByteBuffer.wrap(revBytes).getInt();
        for (Map.Entry<Integer, InetSocketAddress> entry : dicPortAdd.entrySet()) {
            if (entry.getValue().getPort() == revPort) {
                receivePort = entry.getKey();
                break;
            }
        }
        System.out.println("Bridge:接收" + receivePort + "端口内容");

        // 重新构建帧（更新桥端口信息）
        ByteBuffer byteBuffer = ByteBuffer.allocate(8 + length - 8);
        byteBuffer.put(frame, 0, 4); // 源和目标名称
        byteBuffer.putInt(bindAddr.getPort()); // 桥端口
        byteBuffer.put(frame, 8, length - 8); // 剩余数据
        byte[] newFrame = byteBuffer.array();

        // 查找目标端口
        int toProt = -1;
        for (TableEntry entry : table) {
            if (entry.host.equals(aimName)) {
                toProt = entry.port;
                break;
            }
        }

        // 转发逻辑
        if (toProt != -1) {
            if (toProt == receivePort) {
                // 同端口，丢弃
            } else {
                InetSocketAddress targetAddr = dicPortAdd.get(toProt);
                System.out.println("Bridge:向接口" + toProt + "转发");
                sendPacket(newFrame, targetAddr);
            }
        } else {
            // 广播（除接收端口外）
            for (Map.Entry<Integer, InetSocketAddress> entry : dicPortAdd.entrySet()) {
                if (entry.getKey() == receivePort) continue;
                System.out.println("Bridge:向接口" + entry.getKey() + "转发");
                sendPacket(newFrame, entry.getValue());
            }
        }

        // 更新转发表（添加源主机记录）
        boolean exists = false;
        for (TableEntry entry : table) {
            if (entry.host.equals(sourceName)) {
                exists = true;
                entry.time = new Date();
                break;
            }
        }
        if (!exists) {
            table.add(new TableEntry(sourceName, receivePort, new Date()));
        }

        show();
    }

    private void sendPacket(byte[] data, InetSocketAddress addr) {
        try {
            DatagramPacket packet = new DatagramPacket(data, data.length, addr);
            socket.send(packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void show() {
        System.out.println(bindAddr + " \nhost\t\tport\t\ttime");
        SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss yyyy");
        for (TableEntry entry : table) {
            System.out.println(entry.host + "\t\t" + entry.port + "\t\t" + sdf.format(entry.time));
        }
    }

    private void update() {
        long currentTime = System.currentTimeMillis();
        Iterator<TableEntry> iterator = table.iterator();
        while (iterator.hasNext()) {
            TableEntry entry = iterator.next();
            // 超时时间：569850秒（约6.6天，与Python保持一致）
            if (currentTime - entry.time.getTime() > 569850 * 1000L) {
                iterator.remove();
            }
        }
    }

    // 转发表条目
    private static class TableEntry {
        String host;
        int port;
        Date time;

        TableEntry(String host, int port, Date time) {
            this.host = host;
            this.port = port;
            this.time = time;
        }
    }
}