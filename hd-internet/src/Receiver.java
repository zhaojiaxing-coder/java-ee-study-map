import java.util.Scanner;

public class Receiver {
    private static int vR = 0; // 接收方的序号（V(R)）
    private static final int MAX_SEQ = 1; // 序号的最大值（只有0和1）

    // 接收数据帧
    public static void receiveDataFrame(int N_S, String data) {
        System.out.println("接收方收到数据帧：" + data);

        // 模拟数据帧错误（可以通过某些条件随机设置错误）
        if (Math.random() > 0.8) {
            System.out.println("接收到错误的数据帧：" + data);
            sendAck(1 - vR); // 错误数据时发送上次的确认号
            return;
        }

        // 校验数据（此处简化，直接通过模拟数据）
        if (N_S == vR) {
            System.out.println("接收方接收数据帧正确：" + data);
            // 发送确认帧
            sendAck(vR);
            // 更新接收方序号
            vR = 1 - vR;
        } else {
            System.out.println("接收方丢弃数据帧：" + data);
            sendAck(1 - vR); // 不正确的帧，发送上次确认号
        }
    }

    // 发送确认帧
    private static void sendAck(int ackNumber) {
        System.out.println("接收方发送确认帧：" + ackNumber);
        Sender sender = new Sender();
        sender.receiveAck(ackNumber); // 发送确认给发送方
    }

    public static void main(String[] args) {
        // 启动接收方
        Thread receiverThread = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("接收方等待数据...");
                // 这里可以模拟接收方的操作
                try {
                    Thread.sleep(1000); // 假设接收方的操作也有延时
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        receiverThread.start();
    }
}
