package demo2;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.zip.CRC32;

public class ARQServer {
    // 随机模拟参数（可用命令行覆盖）
    private static double DATA_CORRUPT_PROB = 0.0; // 数据帧损坏概率
    private static double DATA_LOSS_PROB    = 0.0; // 数据帧丢失概率（等价：收到但选择“丢弃不处理也不回ACK”）
    private static double ACK_LOSS_PROB     = 0.0; // ACK 丢失概率

    private static final String DELIM = "\\|";     // 解析用
    private static final String DELIM_RAW = "|";   // 拼接用

    private static final Random R = new Random(42);

    public static void main(String[] args) {
        int port = 6000;
        if (args.length >= 1) port = Integer.parseInt(args[0]);
        if (args.length >= 2) DATA_CORRUPT_PROB = Double.parseDouble(args[1]);
        if (args.length >= 3) DATA_LOSS_PROB    = Double.parseDouble(args[2]);
        if (args.length >= 4) ACK_LOSS_PROB     = Double.parseDouble(args[3]);

        System.out.printf("[Server] Listen=%d  corrupt=%.2f  loss=%.2f  ackLoss=%.2f%n",
                port, DATA_CORRUPT_PROB, DATA_LOSS_PROB, ACK_LOSS_PROB);

        int V_R = 0; // 接收方期望的下一帧序号

        try (ServerSocket ss = new ServerSocket(port);
             Socket s = ss.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8))) {

            System.out.println("[Server] Client connected: " + s.getRemoteSocketAddress());

            String line;
            while ((line = in.readLine()) != null) {
                if ("END".equalsIgnoreCase(line)) {
                    System.out.println("[Server] END received. Bye.");
                    break;
                }

                // ===== 模拟“数据帧丢失” =====
                if (R.nextDouble() < DATA_LOSS_PROB) {
                    System.out.println("[Server] 模拟丢失：收到一帧但选择丢弃且不回ACK。");
                    continue; // 既不校验也不回 ACK，迫使发送端超时
                }

                // 解析帧：seq|payload|crc
                String[] parts = line.split(DELIM, 3);
                if (parts.length != 3) {
                    System.out.println("[Server] 非法帧格式（丢弃，不回ACK）: " + line);
                    continue;
                }

                int seq;
                String payload = parts[1];
                long crcClient;
                try {
                    seq = Integer.parseInt(parts[0]);
                    crcClient = Long.parseUnsignedLong(parts[2]);
                } catch (Exception e) {
                    System.out.println("[Server] 帧字段解析失败（丢弃，不回ACK）: " + line);
                    continue;
                }

                // ===== 模拟“数据损坏”：篡改 payload 再做校验 =====
                boolean corrupted = false;
                String payloadForCheck = payload;
                if (R.nextDouble() < DATA_CORRUPT_PROB) {
                    payloadForCheck = payload + "*"; // 篡改
                    corrupted = true;
                    System.out.printf("[Server] 模拟损坏：seq=%d 原='%s' 改='%s'%n", seq, payload, payloadForCheck);
                }

                boolean crcOk = (crcClient == computeCRC(seq, payloadForCheck));
                if (!crcOk) {
                    System.out.printf("[Server] CRC 错误（期望=%d），丢弃数据帧。%n", V_R);
                    // 仍然回当前 V(R) 的 ACK（提示期望的序号）
                    sendAckMaybeLoss(out, V_R);
                    continue;
                }

                // 校验通过后按序号判断
                if (seq == V_R) {
                    // 正确接收
                    System.out.printf("[Server] ✅ 接收成功：seq=%d payload='%s'%s%n",
                            seq, payload, corrupted ? "（但我们校验按损坏内容通过，这里仅用于演示）" : "");
                    // 交付上层...
                    // 翻转期望序号
                    V_R = 1 - V_R;
                } else {
                    System.out.printf("[Server] 重复/乱序帧：期望=%d 实际=%d，丢弃数据帧。%n", V_R, seq);
                }

                // 无论接收/丢弃，都回 ACK(V_R)
                sendAckMaybeLoss(out, V_R);
            }
        } catch (IOException e) {
            System.err.println("[Server] I/O error: " + e.getMessage());
        }
        System.out.println("[Server] Closed.");
    }

    private static void sendAckMaybeLoss(BufferedWriter out, int vR) throws IOException {
        String ack = "ACK" + vR;
        if (R.nextDouble() < ACK_LOSS_PROB) {
            System.out.println("[Server] 模拟 ACK 丢失：" + ack);
            return; // 不发送
        }
        out.write(ack);
        out.write("\n");
        out.flush();
        System.out.println("[Server] → " + ack);
    }

    // 与客户端一致的 CRC 计算：seq(1字节) + payload(UTF-8字节)
    private static long computeCRC(int seq, String payload) {
        CRC32 c = new CRC32();
        c.update((byte)(seq & 0xFF));
        if (payload != null) c.update(payload.getBytes(StandardCharsets.UTF_8));
        return c.getValue();
    }
}
