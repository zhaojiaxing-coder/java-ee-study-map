package a3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

class Host {
    private String mac;
    private String port;
    // 静态Map：存储所有主机的MAC与端口映射
    private static final Map<String, String> hostMap = new LinkedHashMap<>();
    // 初始化主机的MAC和端口,将MAC和端口存入hostMap
    public Host(String mac, String port) {
        this.mac = mac;
        this.port = port;
        hostMap.put(mac, port);
    }
    // 初始化主机数组
    public static void initHosts(Host[] hosts) {
        String[] macs = {//定义mac地址
                "E8-2A-44-E8-E5-00", "E8-2A-44-E8-E5-01", "E8-2A-44-E8-E5-02",
                "E8-2A-44-E8-E5-03", "E8-2A-44-E8-E5-04", "E8-2A-44-E8-E5-05"
        };//定义端口号
        String[] ports = {"0000", "0001", "0002", "0003", "0004", "0005"};
        for (int i = 0; i < hosts.length; i++) {// 循环初始化主机数组
            hosts[i] = new Host(macs[i], ports[i]);
        }
    }

    public static void showHosts() {
        System.out.println("主机列表:");
        System.out.println("主机名 MAC地址             端口");
        System.out.println("-----------------------------------");
        String[] hostNames = {"A", "B", "C", "D", "E", "F"};
        int index = 0;// 索引，用于匹配主机名
        for (Map.Entry<String, String> entry : hostMap.entrySet()) {// 遍历hostMap的键值对
            System.out.printf("%-4s %-18s %s\n", hostNames[index], entry.getKey(), entry.getValue());
            index++;
        }
    }

    public String getMac() { return mac; } // getter方法：获取MAC地址
    public String getPort() { return port; }// getter方法：获取端口
    public static Map<String, String> getHostMap() {// 静态方法：返回不可修改的hostMap
        return Collections.unmodifiableMap(hostMap);
    }
}