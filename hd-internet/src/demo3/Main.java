package demo3;

import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        // ========== 1. 创建网桥 ==========
        Bridge bridge1 = new Bridge("B1", 4); // B1有4个接口
        Bridge bridge2 = new Bridge("B2", 3); // B2有3个接口

        // ========== 2. 创建主机 ==========
        Host hostA = new Host("A");
        Host hostB = new Host("B");
        Host hostC = new Host("C");
        Host hostD = new Host("D");
        Host hostE = new Host("E");
        Host hostF = new Host("F");
        Host hostG = new Host("G");
        Host hostH = new Host("H");

        // ========== 3. 主机连接到网桥（模拟拓扑） ==========
        hostA.connectToBridge(bridge1, 1);
        hostB.connectToBridge(bridge1, 1);
        hostC.connectToBridge(bridge1, 2);
        hostD.connectToBridge(bridge1, 2);
        hostG.connectToBridge(bridge1, 3);
        hostH.connectToBridge(bridge1, 4);
        hostE.connectToBridge(bridge2, 2);
        hostF.connectToBridge(bridge2, 2);
        // 模拟B1的接口3与B2的接口1互联（简化：转发时需手动关联）

        // ========== 4. 定时发送帧（模拟通信过程） ==========
        Timer timer = new Timer();
        int initialDelay = 1000; // 初始延迟1秒
        int period = 3000;       // 每3秒发送一次

        // 任务1：A → B
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                hostA.sendFrame("B", "A到B的消息");
            }
        }, initialDelay);

        // 任务2：F → C
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                hostF.sendFrame("C", "F到C的消息");
            }
        }, initialDelay + 4000);

        // 任务3：B → A
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                hostB.sendFrame("A", "B到A的消息");
            }
        }, initialDelay + 8000);

        // 任务4：模拟结束（可选）
        Timer endTimer = new Timer();
        endTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                timer.cancel();
                endTimer.cancel();
                System.out.println("网桥模拟结束");
            }
        }, initialDelay + 15000);
    }
}