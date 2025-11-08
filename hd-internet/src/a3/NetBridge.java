package a3;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class NetBridge {
    private Map<String, String[]> exchangeTable = new LinkedHashMap<>();  // 按插入顺序保存转发表
    private String bridgeName;
    private Map<String, String> hostToBridgePort = new HashMap<>();// 连接映射（键：MAC或网桥标识，值：端口）
    private NetBridge connectedBridge;  //关联的另一个网桥（用于跨网桥通信）

    public NetBridge(String name) {// 构造方法：带名称的网桥
        this.bridgeName = name;
    }
    public NetBridge() {
        this.bridgeName = "默认网桥";
    }

    // 设置关联的网桥
    public void setConnectedBridge(NetBridge bridge) {
        this.connectedBridge = bridge;
    }

    // 设置连接映射（主机/网桥到端口）
    public void setHostToBridgePort(Map<String, String> map) {
        this.hostToBridgePort = new HashMap<>(map);
    }

    // 显示转发表
    public void showExchangeTable() {
        if (exchangeTable.isEmpty()) {
            System.out.println(bridgeName + "转发表为空");
            return;
        }
        System.out.println(bridgeName + "转发表内容：");
        System.out.println("MAC地址             网桥端口  学习时间");
        System.out.println("-----------------------------------");
        for (Map.Entry<String, String[]> entry : exchangeTable.entrySet()) {// 遍历转发表
            System.out.printf("%-18s %-8s %s\n",
                    entry.getKey(),
                    entry.getValue()[0],
                    entry.getValue()[1]);
        }
    }

    // 处理帧
    public void transferFrame(String frame) {
        // 分割帧为3部分：源MAC、目的MAC、信息
        String[] data = frame.split(" ", 3);
        if (data.length < 3) {
            System.out.println(bridgeName + "错误：帧格式不正确");
            return;
        }
        String srcMac = data[0];
        String dstMac = data[1];
        String info = data[2];// 帧携带的信息

        boolean isSrcExist = exchangeTable.containsKey(srcMac);// 源MAC是否已在转发表中
        boolean isDestExist = exchangeTable.containsKey(dstMac);

        // 更新转发表（学习源地址）
        insertOrUpdateExchangeTable(srcMac, isSrcExist);

        // 转发逻辑
        if (isDestExist) {// 目的MAC在转发表中
            String[] destEntry = exchangeTable.get(dstMac); // 获取目的MAC对应的[端口, 时间]
            if (destEntry != null && destEntry.length > 0) {
                String destPort = destEntry[0];// 目的端口
                String srcPort = getSourcePort(srcMac);  // 获取源端口（发送方连接的端口）

                if (destPort != null && destPort.equals(srcPort)) {
                    System.out.println(bridgeName + "丢弃帧: 目的端口与源端口相同");
                }
                else {
                    if (isBridgePort(destPort)) {// 目的端口是连接另一个网桥的端口
                        System.out.println(bridgeName + "跨网桥转发: 通过端口" + destPort + "转发给" + connectedBridge.bridgeName);
                        connectedBridge.transferFrame(frame);  // 调用关联网桥处理帧（跨网桥转发）
                    } else {
                        System.out.println(bridgeName + "直接转发: 通过端口" + destPort + "转发到" + getHostName(dstMac));
                    }
                }
            }
        }
        else {
            System.out.println(bridgeName + "广播转发: 目的地址不在转发表中，进行广播");
            receiveBroadCast(srcMac, dstMac, info);// 执行广播逻辑
        }
    }

    // 判断端口是否为连接另一个网桥的端口
    private boolean isBridgePort(String port) {
        for (Map.Entry<String, String> entry : hostToBridgePort.entrySet()) {
            // 若端口对应的值是网桥标识（BRIDGE1/BRIDGE2），则为网桥间端口
            if (entry.getValue().equals(port) && (entry.getKey().startsWith("BRIDGE"))) {
                return true;
            }
        }
        return false;
    }

    // 获取源端口（源MAC对应的端口）
    private String getSourcePort(String srcMac) {
        if (hostToBridgePort.containsKey(srcMac)) { // 源是主机（直接获取端口）
            return hostToBridgePort.get(srcMac);
        }
        // 若源是另一个网桥，返回网桥连接的端口
        for (Map.Entry<String, String> entry : hostToBridgePort.entrySet()) {
            if (entry.getKey().startsWith("BRIDGE")) {
                return entry.getValue();
            }
        }
        return null;
    }

    // 更新转发表（学习源地址）
    private void insertOrUpdateExchangeTable(String srcMac, boolean isSrcExist) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");// 时间格式：时:分:秒
        String curPort = getSourcePort(srcMac);   // 源MAC对应的端口
        String date = dateFormat.format(System.currentTimeMillis()); // 当前时间
        exchangeTable.put(srcMac, new String[]{curPort, date}); // 存入/更新转发表

        if (isSrcExist) {
            System.out.println(bridgeName + "学习更新: 源地址 " + getHostName(srcMac) + " 已存在，更新时间 " + date);
        } else {
            System.out.println(bridgeName + "学习新增: 源地址 " + getHostName(srcMac) + " 通过端口 " + curPort + " 学习，时间 " + date);
        }
    }

    // 广播转发
    private void receiveBroadCast(String srcMac, String dstMac, String info) {
        String srcPort = getSourcePort(srcMac);// 源端口（不向源端口广播）
        boolean destinationFound = false; // 是否找到目的主机
        // 遍历所有连接的端口
        for (Map.Entry<String, String> entry : hostToBridgePort.entrySet()) {
            String targetKey = entry.getKey();  // 目标键（MAC或网桥标识）
            String targetPort = entry.getValue(); // 目标端口

            if (!targetPort.equals(srcPort)) {  // 目标端口不等于源端口
                // 目标是另一个网桥（跨网桥广播）
                if (targetKey.equals("BRIDGE1") || targetKey.equals("BRIDGE2")) {
                    System.out.println(bridgeName + "通过端口" + targetPort + "转发给" + connectedBridge.bridgeName);
                    // 转发给关联网桥
                    connectedBridge.transferFrame(srcMac + " " + dstMac + " " + info);
                }
                else {// 否则是主机，正常转发
                    if (targetKey.equals(dstMac)) {
                        System.out.println(bridgeName + "广播成功: 目的主机" + getHostName(targetKey) + "通过端口" + targetPort + "接收");
                        destinationFound = true;
                    } else {// 其他主机（广播到该主机）
                        System.out.println(bridgeName + "广播转发: 通过端口" + targetPort + "转发到主机" + getHostName(targetKey));
                    }
                }
            }
        }

        if (!destinationFound) {
            System.out.println(bridgeName + "广播完成: 目的主机" + getHostName(dstMac) + "未在本网桥连接中");
        }
    }

    // 判断目的主机是否在关联网桥中
    private boolean isDestInConnectedBridge(String dstMac) {
        if (connectedBridge == null) return false;
        //检查 “隔壁网桥里有没有目标主机”→ 有则返回 “在”，否则返回 “不在”
        return connectedBridge.hostToBridgePort.containsKey(dstMac);
    }

    // 将MAC地址转换为主机名
    private String getHostName(String mac) {
        switch (mac) {
            case "E8-2A-44-E8-E5-00": return "A";
            case "E8-2A-44-E8-E5-01": return "B";
            case "E8-2A-44-E8-E5-02": return "C";
            case "E8-2A-44-E8-E5-03": return "D";
            case "E8-2A-44-E8-E5-04": return "E";
            case "E8-2A-44-E8-E5-05": return "F";
            case "BRIDGE1": return "网桥1";
            case "BRIDGE2": return "网桥2";
            default: return "未知主机";
        }
    }

    // 清空转发表
    public void clearExchangeTable() {
        exchangeTable.clear();
        System.out.println(bridgeName + "转发表已清空");
    }
}