package demo3;

import java.util.ArrayList;
import java.util.List;

public class Host {
    private final String name;                // 主机名称（如A、B、C）
    private final List<Bridge> connectedBridges; // 连接的网桥
    private final List<Integer> bridgeInterfaces; // 连接到网桥的接口ID

    public Host(String name) {
        this.name = name;
        this.connectedBridges = new ArrayList<>();
        this.bridgeInterfaces = new ArrayList<>();
    }

    // 主机连接到网桥的指定接口
    public void connectToBridge(Bridge bridge, int interfaceId) {
        connectedBridges.add(bridge);
        bridgeInterfaces.add(interfaceId);
        System.out.println("主机 " + name + " 连接到网桥的接口 " + interfaceId);
    }

    // 发送数据帧到目的主机
    public void sendFrame(String dst, String data) {
        if (connectedBridges.isEmpty()) {
            System.out.println("主机 " + name + " 未连接网桥，无法发送帧");
            return;
        }
        // 简化：假设主机仅连接一个网桥和接口
        Bridge bridge = connectedBridges.get(0);
        int interfaceId = bridgeInterfaces.get(0);
        Frame frame = new Frame(name, dst, data);
        System.out.println("主机 " + name + " 发送帧：" + frame + " 到网桥接口 " + interfaceId);
        bridge.learnAndForward(frame, interfaceId);
    }

    public String getName() {
        return name;
    }
}