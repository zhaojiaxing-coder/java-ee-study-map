package demo2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

// 数据帧类
class Frame {
    int sequenceNumber; // 序号（0或1）
    String data;        // 数据信息
    int checksum;       // 校验码

    public Frame(int sequenceNumber, String data, int checksum) {
        this.sequenceNumber = sequenceNumber;
        this.data = data;
        this.checksum = checksum;
    }
}

// 确认帧类
class AckFrame {
    int ackNumber; // 确认号（0或1）

    public AckFrame(int ackNumber) {
        this.ackNumber = ackNumber;
    }
}

// 模拟信道类
class Channel {
    private boolean simulateError; // 是否模拟数据错误
    private boolean simulateLoss;  // 是否模拟帧丢失
    private boolean firstFrameOnly; // 只对第一帧进行错误/丢失模拟

    public Channel(boolean simulateError, boolean simulateLoss, boolean firstFrameOnly) {
        this.simulateError = simulateError;
        this.simulateLoss = simulateLoss;
        this.firstFrameOnly = firstFrameOnly;
    }

    public void setSimulateError(boolean simulateError) {
        this.simulateError = simulateError;
    }

    public void setSimulateLoss(boolean simulateLoss) {
        this.simulateLoss = simulateLoss;
    }

    // 发送数据帧
    public void sendDataFrame(Frame frame, Receiver receiver, int frameIndex) {
        // 如果只对第一帧进行模拟，且不是第一帧，则不模拟错误/丢失
        if (firstFrameOnly && frameIndex != 0) {
            simulateError = false;
            simulateLoss = false;
        }

        if (simulateLoss) {
            System.out.println("【信道】数据帧丢失");
            return;
        }

        Frame frameToSend = frame;
        if (simulateError) {
            // 篡改数据导致校验错误
            String corruptedData = frame.data + "_error";
            frameToSend = new Frame(frame.sequenceNumber, corruptedData, frame.checksum);
            System.out.println("【信道】数据帧被篡改（错误帧）");
        }

        try {
            receiver.getDataQueue().put(frameToSend);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // 发送确认帧
    public void sendAckFrame(AckFrame ack, Sender sender, int frameIndex) {
        // 如果只对第一帧进行模拟，且不是第一帧，则不模拟错误/丢失
        if (firstFrameOnly && frameIndex != 0) {
            simulateLoss = false;
        }

        if (simulateLoss) {
            System.out.println("【信道】确认帧丢失");
            return;
        }

        try {
            sender.getAckQueue().put(ack);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// 发送方类
class Sender extends Thread {
    private int Vs = 0; // 发送状态变量（0或1）
    private List<String> dataList; // 待发送数据列表
    private int index = 0; // 当前发送数据索引
    private Channel channel;
    private Receiver receiver;
    private BlockingQueue<AckFrame> ackQueue = new ArrayBlockingQueue<>(1); // 确认帧接收队列
    private static final int TIMEOUT = 2000; // 超时时间（毫秒）
    private boolean running = true;

    public Sender(List<String> dataList, Channel channel) {
        this.dataList = dataList;
        this.channel = channel;
    }

    public void setReceiver(Receiver receiver) {
        this.receiver = receiver;
    }

    public BlockingQueue<AckFrame> getAckQueue() {
        return ackQueue;
    }

    public void stopRunning() {
        running = false;
        interrupt();
    }

    // 计算校验和（简单累加ASCII码）
    private int calculateChecksum(String data) {
        int checksum = 0;
        for (char c : data.toCharArray()) {
            checksum += c;
        }
        return checksum;
    }

    @Override
    public void run() {
        System.out.println("发送方启动，开始发送数据...");
        while (index < dataList.size() && running) {
            String data = dataList.get(index);
            int checksum = calculateChecksum(data);
            Frame frame = new Frame(Vs, data, checksum);
            System.out.println("\n发送方：发送数据帧 - 序号：" + frame.sequenceNumber
                    + ", 信息：'" + frame.data + "', 校验码：" + frame.checksum);

            // 发送数据帧，传递当前帧索引用于信道模拟
            channel.sendDataFrame(frame, receiver, index);

            // 等待确认帧（带超时）
            AckFrame ack = null;
            try {
                ack = ackQueue.poll(TIMEOUT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            if (ack != null) {
                System.out.println("发送方：收到确认帧 - 确认号：" + ack.ackNumber);
                if (ack.ackNumber == 1 - Vs) {
                    System.out.println("发送方：确认有效，准备发送下一帧");
                    Vs = 1 - Vs; // 更新发送状态
                    index++;     // 移动到下一个数据
                } else {
                    System.out.println("发送方：确认无效（预期" + (1 - Vs) + "），重发当前帧");
                }
            } else {
                System.out.println("发送方：超时未收到确认，重发当前帧");
            }
        }
        System.out.println("\n发送方：所有数据发送完成");
    }
}

// 接收方类
class Receiver extends Thread {
    private int Vr = 0; // 接收状态变量（0或1）
    private Channel channel;
    private Sender sender;
    private BlockingQueue<Frame> dataQueue = new ArrayBlockingQueue<>(1); // 数据帧接收队列
    private boolean running = true;
    private int frameIndex = 0; // 当前处理的帧索引

    public Receiver(Channel channel, Sender sender) {
        this.channel = channel;
        this.sender = sender;
    }

    public BlockingQueue<Frame> getDataQueue() {
        return dataQueue;
    }

    public void stopRunning() {
        running = false;
        interrupt();
    }

    // 计算校验和（与发送方一致）
    private int calculateChecksum(String data) {
        int checksum = 0;
        for (char c : data.toCharArray()) {
            checksum += c;
        }
        return checksum;
    }

    @Override
    public void run() {
        System.out.println("接收方启动，开始接收数据...");
        while (running) {
            try {
                Frame frame = dataQueue.take(); // 阻塞等待接收数据帧
                System.out.println("\n接收方：收到数据帧 - 序号：" + frame.sequenceNumber
                        + ", 信息：'" + frame.data + "', 校验码：" + frame.checksum);

                int calculatedChecksum = calculateChecksum(frame.data);
                if (calculatedChecksum == frame.checksum) {
                    System.out.println("接收方：校验正确");
                    if (frame.sequenceNumber == Vr) {
                        System.out.println("接收方：序号匹配（预期" + Vr + "），接收数据");
                        Vr = 1 - Vr; // 更新接收状态
                        frameIndex++; // 移动到下一帧索引
                    } else {
                        System.out.println("接收方：序号不匹配（预期" + Vr + "，收到" + frame.sequenceNumber + "）");
                    }
                    // 发送确认帧，传递当前帧索引用于信道模拟
                    AckFrame ack = new AckFrame(Vr);
                    System.out.println("接收方：发送确认帧 - 确认号：" + ack.ackNumber);
                    channel.sendAckFrame(ack, sender, frameIndex - 1);
                } else {
                    System.out.println("接收方：校验错误（计算值：" + calculatedChecksum + "），丢弃帧");
                    // 发送上一次的确认号
                    AckFrame ack = new AckFrame(Vr);
                    System.out.println("接收方：发送确认帧（上一次确认号） - 确认号：" + ack.ackNumber);
                    channel.sendAckFrame(ack, sender, frameIndex - 1);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
        System.out.println("接收方：停止运行");
    }
}

// 主程序
public class StopWaitProtocolSimulation {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        // 获取用户输入的数据
        List<String> dataList = new ArrayList<>();
        System.out.println("=== 停止等待协议模拟程序 ===");
        System.out.println("请输入要发送的数据（输入空行结束）：");

        while (true) {
            System.out.print("输入数据: ");
            String data = scanner.nextLine();
            if (data.isEmpty()) {
                break;
            }
            dataList.add(data);
        }

        if (dataList.isEmpty()) {
            System.out.println("没有输入数据，程序退出。");
            scanner.close();
            return;
        }

        // 选择测试场景
        System.out.println("\n请选择测试场景：");
        System.out.println("1. 正常数据帧通信");
        System.out.println("2. 错误帧通信（数据部分错误）");
        System.out.println("3. 数据帧丢失");
        System.out.println("4. 确认帧丢失");
        System.out.print("请输入场景编号: ");
        int choice = scanner.nextInt();
        scanner.close();

        // 根据选择创建相应的信道
        Channel channel;
        switch (choice) {
            case 1:
                // 正常通信
                channel = new Channel(false, false, false);
                System.out.println("\n=== 开始正常数据帧通信测试 ===");
                break;
            case 2:
                // 错误帧通信（只对第一帧模拟错误）
                channel = new Channel(true, false, true);
                System.out.println("\n=== 开始错误帧通信测试 ===");
                break;
            case 3:
                // 数据帧丢失（只对第一帧模拟丢失）
                channel = new Channel(false, true, true);
                System.out.println("\n=== 开始数据帧丢失测试 ===");
                break;
            case 4:
                // 确认帧丢失（只对第一帧的确认模拟丢失）
                channel = new Channel(false, true, true);
                System.out.println("\n=== 开始确认帧丢失测试 ===");
                break;
            default:
                System.out.println("无效选择，使用默认场景（正常通信）");
                channel = new Channel(false, false, false);
        }

        // 启动发送方和接收方
        Sender sender = new Sender(dataList, channel);
        Receiver receiver = new Receiver(channel, sender);
        sender.setReceiver(receiver);

        receiver.start();
        sender.start();

        // 等待发送方完成
        sender.join();
        // 停止接收方
        receiver.stopRunning();
        receiver.join();

        System.out.println("\n=== 测试结束 ===");
    }
}