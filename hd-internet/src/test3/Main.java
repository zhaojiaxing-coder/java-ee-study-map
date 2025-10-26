package test3;


import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 初始化网桥1的端口映射
        Map<Integer, InetSocketAddress> b1Dic = new HashMap<>();
        b1Dic.put(1, new InetSocketAddress("127.0.0.1", 50031));
        b1Dic.put(2, new InetSocketAddress("127.0.0.1", 50032));
        b1Dic.put(3, new InetSocketAddress("127.0.0.1", 50007));
        b1Dic.put(4, new InetSocketAddress("127.0.0.1", 50008));
        Bridge b1 = new Bridge(new InetSocketAddress("127.0.0.1", 50021), b1Dic);

        // 初始化网段
        Segment s1 = new Segment(
                new InetSocketAddress("127.0.0.1", 50031),
                new InetSocketAddress[]{new InetSocketAddress("127.0.0.1", 50021)}
        );

        // 初始化主机
        Host h1 = new Host("h1", new int[]{1},
                new InetSocketAddress("127.0.0.1", 50001),
                new InetSocketAddress("127.0.0.1", 50031)
        );
        Host h2 = new Host("h2", new int[]{1},
                new InetSocketAddress("127.0.0.1", 50002),
                new InetSocketAddress("127.0.0.1", 50031)
        );
        Host h7 = new Host("h7", new int[]{3},
                new InetSocketAddress("127.0.0.1", 50007),
                new InetSocketAddress("127.0.0.1", 50021)
        );
        Host h8 = new Host("h8", new int[]{4},
                new InetSocketAddress("127.0.0.1", 50008),
                new InetSocketAddress("127.0.0.1", 50021)
        );
        Host h3 = new Host("h3", new int[]{2},
                new InetSocketAddress("127.0.0.1", 50003),
                new InetSocketAddress("127.0.0.1", 50032)
        );
        Host h4 = new Host("h4", new int[]{2},
                new InetSocketAddress("127.0.0.1", 50004),
                new InetSocketAddress("127.0.0.1", 50032)
        );

        Segment s2 = new Segment(
                new InetSocketAddress("127.0.0.1", 50032),
                new InetSocketAddress[]{
                        new InetSocketAddress("127.0.0.1", 50021),
                        new InetSocketAddress("127.0.0.1", 50022)
                }
        );
        Segment s3 = new Segment(
                new InetSocketAddress("127.0.0.1", 50033),
                new InetSocketAddress[]{new InetSocketAddress("127.0.0.1", 50022)}
        );

        // 初始化网桥2的端口映射
        Map<Integer, InetSocketAddress> b2Dic = new HashMap<>();
        b2Dic.put(1, new InetSocketAddress("127.0.0.1", 50032));
        b2Dic.put(2, new InetSocketAddress("127.0.0.1", 50033));
        Bridge b2 = new Bridge(new InetSocketAddress("127.0.0.1", 50022), b2Dic);

        Host h5 = new Host("h5", new int[]{2},
                new InetSocketAddress("127.0.0.1", 50005),
                new InetSocketAddress("127.0.0.1", 50033)
        );
        Host h6 = new Host("h6", new int[]{2},
                new InetSocketAddress("127.0.0.1", 50006),
                new InetSocketAddress("127.0.0.1", 50033)
        );

        // 交互循环
        Scanner scanner = new Scanner(System.in);
        while (true) {
            TimeUnit.SECONDS.sleep(3);
            System.out.println("1、传输\n2、显示转发表\n3、退出\n请输入：");
            String op1 = scanner.nextLine().trim();

            if (op1.equals("1")) {
                System.out.print("source host：");
                String source = scanner.nextLine().trim();
                System.out.print("Enter Aim: ");
                String aim = scanner.nextLine().trim();

                switch (source) {
                    case "h1":
                        h1.sendInfo(aim);
                        break;
                    case "h2":
                        h2.sendInfo(aim);
                        break;
                    case "h3":
                        h3.sendInfo(aim);
                        break;
                    case "h4":
                        h4.sendInfo(aim);
                        break;
                    case "h5":
                        h5.sendInfo(aim);
                        break;
                    case "h6":
                        h6.sendInfo(aim);
                        break;
                    case "h7":
                        h7.sendInfo(aim);
                        break;
                    case "h8":
                        h8.sendInfo(aim);
                        break;
                    default:
                        System.out.println("未知主机");
                }
            } else if (op1.equals("2")) {
                b1.show();
                System.out.println();
                b2.show();
            } else if (op1.equals("3")) {
                break;
            } else {
                System.out.println("您的输入有误,请重新输入");
            }
        }
        scanner.close();
        System.exit(0);
    }
}