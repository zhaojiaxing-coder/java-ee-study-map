package d2;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/**
 * 停止等待ARQ协议工具类：封装CRC校验、帧处理、公共配置
 */
public class ARQUtils {
    // 网络配置（客户端→服务器的通信端口）
    public static final String SERVER_IP = "127.0.0.1";  // 服务器IP（本地测试用）
    public static final int SERVER_PORT = 9999;          // 服务器监听端口
    public static final int CLIENT_PORT = 8888;          // 客户端端口
    public static final int TIMEOUT = 3000;              // 客户端超时时间（3秒）

    // CRC32校验配置
    private static final int CRC_POLYNOMIAL = 0xEDB88320;
    private static final int CRC_INIT = 0xFFFFFFFF;

    // 异常场景模拟概率
    public static final double FRAME_ERROR_PROB = 0.3;  // 服务器接收错误帧概率
    public static final double FRAME_LOSS_PROB = 0.2;   // 客户端发送帧丢失概率
    public static final double ACK_LOSS_PROB = 0.2;     // 服务器发送确认帧丢失概率

    /**
     * 计算数据的CRC32校验值
     */
    public static int calculateCRC32(byte[] data) {
        int crc = CRC_INIT;
        for (byte b : data) {
            crc ^= (b & 0xFF);
            for (int i = 0; i < 8; i++) {
                crc = (crc & 1) != 0 ? (crc >>> 1) ^ CRC_POLYNOMIAL : crc >>> 1;
            }
        }
        return crc ^ 0xFFFFFFFF;
    }

    /**
     * 客户端构建数据帧：1字节序号 + N字节信息 + 4字节CRC（小端序）
     */
    public static byte[] buildDataFrame(int seqNum, String info) {
        byte[] infoBytes = info.getBytes(StandardCharsets.UTF_8);
        int crc = calculateCRC32(infoBytes);

        ByteBuffer frameBuf = ByteBuffer.allocate(1 + infoBytes.length + 4)
                .order(java.nio.ByteOrder.LITTLE_ENDIAN);
        frameBuf.put((byte) seqNum);          // 帧序号（0/1）
        frameBuf.put(infoBytes);              // 客户端要发送的信息
        frameBuf.putInt(crc);                 // CRC校验码

        return frameBuf.array();
    }

    /**
     * 服务器解析客户端发送的帧：提取序号、信息、校验码
     */
    public static Frame parseDataFrame(byte[] frame) {
        int seqNum = frame[0] & 0xFF; // 帧序号（转为无符号整数）
        int infoLen = frame.length - 1 - 4; // 信息长度 = 总长度 - 序号字节 - CRC字节
        byte[] infoBytes = new byte[infoLen];

        System.arraycopy(frame, 1, infoBytes, 0, infoLen);
        ByteBuffer crcBuf = ByteBuffer.wrap(frame, 1 + infoLen, 4)
                .order(java.nio.ByteOrder.LITTLE_ENDIAN);
        int receivedCRC = crcBuf.getInt();

        return new Frame(seqNum, new String(infoBytes, StandardCharsets.UTF_8), receivedCRC);
    }

    /**
     * 数据帧实体类：封装序号、信息、校验码
     */
    public static class Frame {
        public int seqNum;    // 帧序号（0/1）
        public String info;   // 客户端发送的信息
        public int crc;       // 校验码

        public Frame(int seqNum, String info, int crc) {
            this.seqNum = seqNum;
            this.info = info;
            this.crc = crc;
        }
    }
}