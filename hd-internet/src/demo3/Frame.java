package demo3;

public class Frame {
    private String src;   // 源地址
    private String dest;   // 目的地址
    private String data;  // 数据内容

    public Frame(String src, String dest, String data) {
        this.src = src;
        this.dest = dest;
        this.data = data;
    }

    public String getSrc() { return src; }
    public String getDest() { return dest; }
    public String getData() { return data; }

    @Override
    public String toString() {
        return "Frame [src=" + src + ", dst=" + dest + ", data=" + data + "]";
    }
}