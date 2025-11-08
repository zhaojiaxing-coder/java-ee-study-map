package test3;

/**
 * 网段枚举：定义所有网段及其包含的主机
 */
public enum Segment {
    S1("S1", new String[]{"A", "B"}),
    S2("S2", new String[]{"C", "D"}), // B₁和B₂通过此网段互联
    S3("S3", new String[]{"G"}),
    S4("S4", new String[]{"H"}),
    S5("S5", new String[]{"E", "F"});

    private final String id;
    private final String[] hosts;

    Segment(String id, String[] hosts) {
        this.id = id;
        this.hosts = hosts;
    }

    // 根据主机名获取所属网段
    public static Segment getByHost(String host) {
        for (Segment s : values()) {
            for (String h : s.hosts) {
                if (h.equalsIgnoreCase(host)) {
                    return s;
                }
            }
        }
        return null;
    }

    public String getId() { return id; }
}