package demo3;

public class TableEntry {
    private String address;   // 主机地址
    private int interfaceId;  // 进入网桥的接口ID
    private long time;        // 记录条目更新时间

    public TableEntry(String address, int interfaceId) {
        this.address = address;
        this.interfaceId = interfaceId;
        this.time = System.currentTimeMillis(); // 初始化时间为当前系统时间
    }

    public String getAddress() { return address; }
    public int getInterfaceId() { return interfaceId; }
    public long getTime() { return time; }

    // 更新条目时间（模拟“刷新”老化时间）
    public void updateTime() {
        this.time = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "TableEntry [address=" + address + ", interfaceId=" + interfaceId + ", time=" + time + "]";
    }
}