package demo2;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.zip.CRC32;

public class ARQClient {
    private static final long TIMEOUT_MS = 800; // 超时重传定时器
    private static final String DELIM = "|";    // 帧拼接用

    public static void main(String[] args) {
        String host = "127.0.0.1";
        int port = 6000;
        if (args.length >= 1) host = args[0];
        if (args.length >= 2) port = Integer.parseInt(args[1]);

        System.out.printf("[Client] Connect to %s:%d  (输入 -1 退出)%n", host, port);

        try (Socket s = new Socket(host, port)) {
            s.setSoTimeout((int) TIMEOUT_MS); // 读超时 -> 触发重传
            try (BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
                 BufferedWriter out = new BufferedWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8));
                 Scanner sc = new Scanner(System.in, String.valueOf(StandardCharsets.UTF_8))) {

                int V_S = 0; // 当前帧序号
                while (true) {
                    System.out.print("[Client] 请输入要发送的消息：");
                    if (!sc.hasNextLine()) break;
                    String payload = sc.nextLine();
                    if ("-1".equals(payload.trim())) {
                        out.write("END\n");
                        out.flush();
                        break;
                    }

                    // 构造帧：seq|payload|crc
                    final int seq = V_S;
                    final long crc = computeCRC(seq, payload);
                    final String frame = seq + DELIM + payload + DELIM + Long.toUnsignedString(crc);

                    boolean sentOk = false;
                    while (!sentOk) {
                        System.out.printf("[Client] 发送帧：seq=%d payload='%s' crc=%08X%n", seq, payload, crc);
                        out.write(frame);
                        out.write("\n");
                        out.flush();

                        // 等待ACK，超时则重传
                        try {
                            String ack = in.readLine();
                            if (ack == null) {
                                System.out.println("[Client] 服务器断开。");
                                return;
                            }
                            System.out.println("[Client] 收到：" + ack);

                            // 规则：需要 ACK(1 - V_S)
                            String expect = "ACK" + (1 - V_S);
                            if (ack.trim().equals(expect)) {
                                V_S = 1 - V_S; // 切换序号，进入下一帧
                                System.out.println("[Client] ✅ 确认匹配，继续下一帧。\n");
                                sentOk = true;
                            } else {
                                System.out.println("[Client] 确认不匹配，继续等待或超时重传。");
                                // 继续读，直到 readLine 超时，然后重发
                            }
                        } catch (SocketTimeoutException te) {
                            System.out.println("[Client] ⏳ 超时未收到 ACK，重传该帧。");
                            // 重新循环 -> 重发
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("[Client] I/O error: " + e.getMessage());
        }
        System.out.println("[Client] Closed.");
    }

    // 与服务器一致的 CRC 计算：seq(1字节) + payload(UTF-8字节)
    private static long computeCRC(int seq, String payload) {
        CRC32 c = new CRC32();
        c.update((byte) (seq & 0xFF));
        if (payload != null) c.update(payload.getBytes(StandardCharsets.UTF_8));
        return c.getValue();
    }
}
