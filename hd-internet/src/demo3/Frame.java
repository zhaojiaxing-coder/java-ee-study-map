package demo3;

public class Frame {
    private String src;   // 源地址
    private String dst;   // 目的地址
    private String data;  // 数据内容

    public Frame(String src, String dst, String data) {
        this.src = src;
        this.dst = dst;
        this.data = data;
    }

    public String getSrc() { return src; }
    public String getDst() { return dst; }
    public String getData() { return data; }

    @Override
    public String toString() {
        return "Frame [src=" + src + ", dst=" + dst + ", data=" + data + "]";
    }
}