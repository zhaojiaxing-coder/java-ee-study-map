package test3;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 网桥地址定义（提前声明，方便引用）
        InetSocketAddress b1Addr = new InetSocketAddress("127.0.0.1", 30021);
        InetSocketAddress b2Addr = new InetSocketAddress("127.0.0.1", 30022);

        // 网段设备（关键：S2添加对方网桥地址）
        List<InetSocketAddress> s1Devices = new ArrayList<>();
        s1Devices.add(new InetSocketAddress("127.0.0.1", 30011)); // A
        s1Devices.add(new InetSocketAddress("127.0.0.1", 30012)); // B

        List<InetSocketAddress> s2Devices = new ArrayList<>();
        s2Devices.add(new InetSocketAddress("127.0.0.1", 30013)); // C
        s2Devices.add(new InetSocketAddress("127.0.0.1", 30014)); // D
        s2Devices.add(b2Addr); // S2包含B2地址（供B1广播到B2）
        s2Devices.add(b1Addr); // S2包含B1地址（供B2广播到B1）

        List<InetSocketAddress> s3Devices = new ArrayList<>();
        s3Devices.add(new InetSocketAddress("127.0.0.1", 30015)); // G

        List<InetSocketAddress> s4Devices = new ArrayList<>();
        s4Devices.add(new InetSocketAddress("127.0.0.1", 30016)); // H

        List<InetSocketAddress> s5Devices = new ArrayList<>();
        s5Devices.add(new InetSocketAddress("127.0.0.1", 30017)); // E
        s5Devices.add(new InetSocketAddress("127.0.0.1", 30018)); // F

        // 初始化B1网桥（使用上述设备列表）
        Map<Integer, Segment> b1PortSegments = new HashMap<>();
        b1PortSegments.put(1, Segment.S1);
        b1PortSegments.put(2, Segment.S2);
        b1PortSegments.put(3, Segment.S3);
        b1PortSegments.put(4, Segment.S4);

        Map<Segment, List<InetSocketAddress>> b1Segments = new HashMap<>();
        b1Segments.put(Segment.S1, s1Devices);
        b1Segments.put(Segment.S2, s2Devices); // S2包含B2地址
        b1Segments.put(Segment.S3, s3Devices);
        b1Segments.put(Segment.S4, s4Devices);

        Bridge b1 = new Bridge("B1", b1Addr, b1PortSegments, b1Segments);

        // 初始化B2网桥（使用上述设备列表）
        Map<Integer, Segment> b2PortSegments = new HashMap<>();
        b2PortSegments.put(1, Segment.S2);
        b2PortSegments.put(2, Segment.S5);

        Map<Segment, List<InetSocketAddress>> b2Segments = new HashMap<>();
        b2Segments.put(Segment.S2, s2Devices); // S2包含B1地址
        b2Segments.put(Segment.S5, s5Devices);

        Bridge b2 = new Bridge("B2", b2Addr, b2PortSegments, b2Segments);

        // 主机初始化（不变）
        Host a = new Host("A", new InetSocketAddress("127.0.0.1", 30011), List.of(b1Addr));
        Host b = new Host("B", new InetSocketAddress("127.0.0.1", 30012), List.of(b1Addr));
        Host c = new Host("C", new InetSocketAddress("127.0.0.1", 30013), List.of(b1Addr, b2Addr));
        Host d = new Host("D", new InetSocketAddress("127.0.0.1", 30014), List.of(b1Addr, b2Addr));
        Host g = new Host("G", new InetSocketAddress("127.0.0.1", 30015), List.of(b1Addr));
        Host h = new Host("H", new InetSocketAddress("127.0.0.1", 30016), List.of(b1Addr));
        Host e = new Host("E", new InetSocketAddress("127.0.0.1", 30017), List.of(b2Addr));
        Host f = new Host("F", new InetSocketAddress("127.0.0.1", 30018), List.of(b2Addr));

        // 交互界面
        Scanner scanner = new Scanner(System.in);
        while (true) {
            TimeUnit.SECONDS.sleep(2);
            System.out.println("\n===== 网桥拓扑测试菜单 =====");
            System.out.println("1、发送帧  2、显示转发表  3、退出");
            System.out.print("请选择操作：");
            String op = scanner.nextLine().trim();

            switch (op) {
                case "1":
                    System.out.print("源主机（A/B/C/D/G/H/E/F）：");
                    String source = scanner.nextLine().trim();
                    System.out.print("目标主机：");
                    String target = scanner.nextLine().trim();
                    sendFrame(source, target, a, b, c, d, g, h, e, f);
                    break;
                case "2":
                    System.out.println("\n----- 网桥B1转发表 -----");
                    b1.showForwardTable();
                    System.out.println("\n----- 网桥B2转发表 -----");
                    b2.showForwardTable();
                    break;
                case "3":
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("输入错误，请重试！");
            }
        }
    }

    private static void sendFrame(String sourceName, String targetName, Host... hosts) {
        for (Host host : hosts) {
            if (host.getName().equals(sourceName)) {
                host.sendFrame(targetName);
                System.out.println(">>> " + sourceName + " 已向 " + targetName + " 发送帧");
                return;
            }
        }
        System.out.println("未知主机：" + sourceName);
    }
}