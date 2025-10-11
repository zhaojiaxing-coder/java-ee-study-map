

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9000);
        System.out.println("服务器启动成功，等待客户端连接...");
        Socket socket = serverSocket.accept();
        System.out.println("客户端已连接");

        InputStream in = socket.getInputStream();
        DataInputStream dataInputStream = new DataInputStream(in);
        OutputStream out = socket.getOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(out);

        String data = "";
        int n = 1;
        boolean flag = false;

        while (true) {
            try {
                String receiveData = dataInputStream.readUTF();
                if (receiveData.equals("$")) {
                    dataOutputStream.writeUTF("$");
                    if (!flag) {
                        flag = true;
                        continue;
                    } else {
                        break;
                    }
                }

                String[] parts = receiveData.split(",");
                String da = parts[0];
                char m = (char) convertBinaryToDecimal(Long.parseLong(da));
                String c = parts[1];

                int r = new Random().nextInt(3); // 0-2的随机数，模拟三种场景
                if (r == 0) {
                    // 场景1：用原始校验码校验，正确则确认
                    String d = Tools.isRightData(da, "1011", c);
                    if (d.isEmpty()) {
                        System.out.println("服务器接收的数据: " + receiveData + "（字符：" + m + "）");
                        System.out.println("发送ack" + n);
                        dataOutputStream.writeUTF("ack" + n);
                        data += m;
                        n++;
                    }
                } else if (r == 1) {
                    // 场景2：修改校验码，模拟数据错误
                    String modifiedC = change(c);
                    String d = Tools.isRightData(da, "1011", modifiedC);
                    if (!d.isEmpty()) {
                        System.out.println("服务器接收数据出错（校验码被修改）");
                        System.out.println("校验结果为：" + d);
                        dataOutputStream.writeUTF("nak");
                    }
                } else if (r == 2) {
                    // 场景3：模拟数据丢失
                    System.out.println("服务器未接收到数据（模拟丢失）");
                    dataOutputStream.writeUTF("lose");
                }
            } catch (Exception e) {
                e.printStackTrace(); // 打印异常，便于调试
            }
        }

        System.out.println("数据传输结束");
        System.out.println("服务器最终收到的数据为：" + data);

        // 关闭资源
        dataInputStream.close();
        dataOutputStream.close();
        socket.close();
        serverSocket.close();
    }

    // 二进制转十进制
    public static int convertBinaryToDecimal(long num) {
        int decimalNumber = 0, i = 0;
        long remainder;
        while (num != 0) {
            remainder = num % 10;
            num /= 10;
            decimalNumber += remainder * Math.pow(2, i);
            ++i;
        }
        return decimalNumber;
    }

    // 修改校验码最后一位（0变1，1变0）
    public static String change(String str) {
        if (str.isEmpty()) return str;
        String s = str.substring(0, str.length() - 1);
        char a = str.charAt(str.length() - 1);
        s += (a == '0') ? "1" : "0";
        return s;
    }
}