package test3;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

/** 主类：初始化网络拓扑并提供交互界面 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 1. 定义网桥地址（使用本地回环地址，端口区分不同网桥）
        InetSocketAddress b1Addr = new InetSocketAddress("127.0.0.1", 30021); // B1端口
        InetSocketAddress b2Addr = new InetSocketAddress("127.0.0.1", 30022); // B2端口
        List<InetSocketAddress> allBridges = List.of(b1Addr, b2Addr);

        // 2. 定义各网段包含的设备（主机+关联网桥的接口）
        // S1网段：包含主机A、B，关联B1的接口
        List<InetSocketAddress> s1Devices = new ArrayList<>();
        s1Devices.add(new InetSocketAddress("127.0.0.1", 30011)); // 主机A端口
        s1Devices.add(new InetSocketAddress("127.0.0.1", 30012)); // 主机B端口
        s1Devices.add(b1Addr); // B1在S1的接口

        // S2网段：包含主机C、D，关联B1和B2的接口（两个网桥通过S2互联）
        List<InetSocketAddress> s2Devices = new ArrayList<>();
        s2Devices.add(new InetSocketAddress("127.0.0.1", 30013)); // 主机C端口
        s2Devices.add(new InetSocketAddress("127.0.0.1", 30014)); // 主机D端口
        s2Devices.add(b1Addr); // B1在S2的接口
        s2Devices.add(b2Addr); // B2在S2的接口

        // S3网段：包含主机G，关联B1的接口
        List<InetSocketAddress> s3Devices = new ArrayList<>();
        s3Devices.add(new InetSocketAddress("127.0.0.1", 30015)); // 主机G端口
        s3Devices.add(b1Addr); // B1在S3的接口

        // S4网段：包含主机H，关联B1的接口
        List<InetSocketAddress> s4Devices = new ArrayList<>();
        s4Devices.add(new InetSocketAddress("127.0.0.1", 30016)); // 主机H端口
        s4Devices.add(b1Addr); // B1在S4的接口

        // S5网段：包含主机E、F，关联B2的接口
        List<InetSocketAddress> s5Devices = new ArrayList<>();
        s5Devices.add(new InetSocketAddress("127.0.0.1", 30017)); // 主机E端口
        s5Devices.add(new InetSocketAddress("127.0.0.1", 30018)); // 主机F端口
        s5Devices.add(b2Addr); // B2在S5的接口

        // 3. 初始化网桥B1（管理S1、S2、S3、S4）
        Map<Integer, Segment> b1PortMap = new HashMap<>(); // 端口→网段绑定
        b1PortMap.put(1, Segment.S1);   // 端口1连接S1
        b1PortMap.put(2, Segment.S2);   // 端口2连接S2
        b1PortMap.put(3, Segment.S3);   // 端口3连接S3
        b1PortMap.put(4, Segment.S4);   // 端口4连接S4

        Map<Segment, List<InetSocketAddress>> b1Segments = new HashMap<>(); // 管理的网段→设备
        b1Segments.put(Segment.S1, s1Devices);
        b1Segments.put(Segment.S2, s2Devices);
        b1Segments.put(Segment.S3, s3Devices);
        b1Segments.put(Segment.S4, s4Devices);

        Bridge b1 = new Bridge("B1", b1Addr, b1PortMap, b1Segments, allBridges);

        // 4. 初始化网桥B2（仅管理S2、S5，严格限制）
        Map<Integer, Segment> b2PortMap = new HashMap<>();
        b2PortMap.put(1, Segment.S2);   // 端口1连接S2
        b2PortMap.put(2, Segment.S5);   // 端口2连接S5

        Map<Segment, List<InetSocketAddress>> b2Segments = new HashMap<>();
        b2Segments.put(Segment.S2, s2Devices); // 仅管理S2
        b2Segments.put(Segment.S5, s5Devices); // 仅管理S5

        Bridge b2 = new Bridge("B2", b2Addr, b2PortMap, b2Segments, allBridges);

        // 5. 初始化主机（每个主机只关联所在网段的网桥）
        Host a = new Host("A", new InetSocketAddress("127.0.0.1", 30011), List.of(b1Addr)); // S1→B1
        Host b = new Host("B", new InetSocketAddress("127.0.0.1", 30012), List.of(b1Addr)); // S1→B1
        Host c = new Host("C", new InetSocketAddress("127.0.0.1", 30013), List.of(b1Addr, b2Addr)); // S2→B1+B2
        Host d = new Host("D", new InetSocketAddress("127.0.0.1", 30014), List.of(b1Addr, b2Addr)); // S2→B1+B2
        Host g = new Host("G", new InetSocketAddress("127.0.0.1", 30015), List.of(b1Addr)); // S3→B1
        Host h = new Host("H", new InetSocketAddress("127.0.0.1", 30016), List.of(b1Addr)); // S4→B1
        Host e = new Host("E", new InetSocketAddress("127.0.0.1", 30017), List.of(b2Addr)); // S5→B2
        Host f = new Host("F", new InetSocketAddress("127.0.0.1", 30018), List.of(b2Addr)); // S5→B2

        // 6. 交互界面
        Scanner scanner = new Scanner(System.in);
        while (true) {
            TimeUnit.SECONDS.sleep(1);
            System.out.println("\n===== 网桥拓扑测试菜单 =====");
            System.out.println("1、发送帧  2、显示转发表  3、退出");
            System.out.print("请选择操作：");
            String op = scanner.nextLine().trim();

            switch (op) {
                case "1":
                    System.out.print("源主机（A/B/C/D/G/H/E/F）：");
                    String source = scanner.nextLine().trim().toUpperCase();
                    System.out.print("目标主机：");
                    String target = scanner.nextLine().trim().toUpperCase();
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

    /** 调用源主机发送帧 */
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