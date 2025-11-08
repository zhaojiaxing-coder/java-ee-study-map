package a3;

import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    private static final int FRAME_INTERVAL = 2000;//发送间隔

    public static void main(String[] args) {
        System.out.println("=== 实验三：网桥原理模拟（跨网桥通信） ===");
        System.out.println("实验内容：网桥1与网桥2通过端口1互连，模拟跨网桥转发");
        System.out.println("拓扑图连接关系：");
        System.out.println("网桥1连接：A(端口2)、B(端口3)、C(端口4)、F(端口5)、网桥2(端口1)");
        System.out.println("网桥2连接：D(端口2)、E(端口3)、网桥1(端口1)");
        System.out.println("通信顺序：A→B(网桥1), F→D(跨网桥), E→C(跨网桥)");
        System.out.println("====================================\n");

        System.out.println("1. 初始化主机信息：");
        Host[] hosts = new Host[6];
        Host.initHosts(hosts);//初始化主机数组
        Host.showHosts(); // 打印主机列表
        System.out.println();

        // 初始化网桥并配置连接关系（核心修改：添加网桥间连接）
        System.out.println("2. 初始化网桥及连接关系：");
        NetBridge netBridge1 = new NetBridge("网桥1");
        NetBridge netBridge2 = new NetBridge("网桥2");
        // 关键：建立网桥间的关联（互相知道对方的存在）
        netBridge1.setConnectedBridge(netBridge2);  // 网桥1关联网桥2
        netBridge2.setConnectedBridge(netBridge1);  // 网桥2关联网桥1

        // 配置网桥1的连接映射（主机和网桥2的连接关系）
        Map<String, String> bridge1Ports = new HashMap<>();
        bridge1Ports.put("BRIDGE2", "1");
        bridge1Ports.put("E8-2A-44-E8-E5-00", "2");
        bridge1Ports.put("E8-2A-44-E8-E5-01", "3");
        bridge1Ports.put("E8-2A-44-E8-E5-02", "4");
        bridge1Ports.put("E8-2A-44-E8-E5-05", "5");
        netBridge1.setHostToBridgePort(bridge1Ports);//将上面配置好的 “设备 - 端口” 映射关系（bridge1Ports）设置给网桥 1。

        // 关键：网桥2的连接映射（包含主机和网桥1）
        // 用特殊标识"BRIDGE1"表示网桥1连接到网桥2的端口1
        Map<String, String> bridge2Ports = new HashMap<>();
        bridge2Ports.put("BRIDGE1", "1");
        bridge2Ports.put("E8-2A-44-E8-E5-03", "2");
        bridge2Ports.put("E8-2A-44-E8-E5-04", "3");
        netBridge2.setHostToBridgePort(bridge2Ports);//将上面配置好的 “设备 - 端口” 映射关系（bridge2Ports）设置给网桥 2。


        System.out.println("网桥1连接：A(端口2)、B(端口3)、C(端口4)、F(端口5)、网桥2(端口1)");
        System.out.println("网桥2连接：D(端口2)、E(端口3)、网桥1(端口1)");
        System.out.println();

        // 通信帧数组（测试跨网桥通信）
        String[][] topologyFrames = {
                {"E8-2A-44-E8-E5-00 E8-2A-44-E8-E5-02 A发送数据给C", "1"},
                {"E8-2A-44-E8-E5-05 E8-2A-44-E8-E5-04 F发送数据给E", "1"},
                {"E8-2A-44-E8-E5-03 E8-2A-44-E8-E5-02 D发送数据给C", "2"},
                {"E8-2A-44-E8-E5-05 E8-2A-44-E8-E5-02 F发送数据给A", "1"},
        };

        // 定时执行通信模拟
        Timer timer = new Timer();// 创建定时器
        for (int i = 0; i < topologyFrames.length; i++) {// 遍历通信帧数组
            final int frameIndex = i;// 记录当前帧索引（用于定时任务）
            timer.schedule(new TimerTask() {// 安排定时任务
                @Override
                public void run() {
                    System.out.println("\n--- 第 " + (frameIndex + 1) + " 次通信 ---");
                    String frame = topologyFrames[frameIndex][0];// 获取当前帧内容
                    String bridgeId = topologyFrames[frameIndex][1];// 获取处理的网桥ID
                    System.out.println("发送帧: " + frame + " (由" + (bridgeId.equals("1") ? "网桥1" : "网桥2") + "处理)");

                    // 由指定网桥处理当前帧
                    if (bridgeId.equals("1")) {
                        netBridge1.transferFrame(frame);
                    } else {
                        netBridge2.transferFrame(frame);
                    }

                    System.out.println("\n网桥1当前转发表状态:");
                    netBridge1.showExchangeTable();
                    System.out.println("\n网桥2当前转发表状态:");
                    netBridge2.showExchangeTable();

                    // 最后一次通信后结束程序
                    if (frameIndex == topologyFrames.length - 1) {
                        System.out.println("\n=== 拓扑图通信模拟完成 ===");
                        System.out.println("网桥1最终转发表状态:");
                        netBridge1.showExchangeTable();
                        System.out.println("\n网桥2最终转发表状态:");
                        netBridge2.showExchangeTable();
                        System.out.println("\n程序结束。");
                        timer.cancel();// 取消定时器
                    }
                }
            }, (i + 1) * FRAME_INTERVAL);// 任务执行时间：第i+1个间隔（如第1次2秒后）
        }

        System.out.println("开始模拟通信过程...（程序将在" + (topologyFrames.length * FRAME_INTERVAL / 1000) + "秒后自动结束）");
    }
}