package test3;

/** 网段枚举：仅作为标识，无任何主机绑定 */
public enum Segment {
    S1("S1"),
    S2("S2"),
    S3("S3"),
    S4("S4"),
    S5("S5");

    private final String id;

    Segment(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}