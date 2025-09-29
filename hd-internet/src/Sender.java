import java.util.Scanner;

public class Sender implements Runnable {
    private static final int MAX_SEQ = 1; // 序号的最大值（只有0和1）
    private int vS = 0; // 发送方的序号（V(S)）
    private int N_S = 0; // 当前发送的序号
    private String dataFrame; // 数据帧
    private boolean ackReceived = false; // 是否收到确认帧

    // 发送数据帧
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            // 从键盘获取数据帧
            System.out.print("请输入要发送的数据内容：");
            dataFrame = scanner.nextLine();

            // 发送方设置序号
            N_S = vS;
            System.out.println("发送方发送数据帧：" + dataFrame + " 序号：" + N_S);

            // 发送数据帧给接收方
            Receiver.receiveDataFrame(N_S, dataFrame);

            // 等待确认帧
            while (!ackReceived) {
                try {
                    Thread.sleep(100); // 等待确认
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // 收到确认帧后，更新序号并继续发送下一个数据帧
            vS = 1 - vS; // 切换序号
            ackReceived = false; // 重置确认状态
        }
    }

    // 模拟接收确认帧
    public void receiveAck(int ackNumber) {
        if (ackNumber == vS) {
            ackReceived = true;
            System.out.println("收到确认帧：" + ackNumber);
        } else {
            System.out.println("确认帧无效，序号不匹配");
        }
    }

    public static void main(String[] args) {
        Sender sender = new Sender();
        Thread senderThread = new Thread(sender);
        senderThread.start();
    }
}
