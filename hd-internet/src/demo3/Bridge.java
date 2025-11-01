package demo3;

import java.util.HashMap;
import java.util.Map;

public class Bridge {
    private final String name;                         // 网桥名称（如B1、B2）
    private final Map<String, TableEntry> forwardingTable; // 转发表：键=源地址，值=条目
    private final int[] interfaces;                    // 网桥的接口列表（编号从1开始）

    public Bridge(String name, int numInterfaces) {
        this.name = name;
        this.forwardingTable = new HashMap<>();
        this.interfaces = new int[numInterfaces];
        for (int i = 0; i < numInterfaces; i++) {
            interfaces[i] = i + 1; // 接口编号从1开始
        }
    }

    /**
     * 处理接收到的帧，完成 自学习 和 转发
     *
     * @param frame             接收的帧
     * @param incomingInterface 帧进入网桥的接口ID
     */
    public void learnAndForward(Frame frame, int incomingInterface) {
        System.out.println("网桥 " + name + " 收到帧：" + frame + "，来自接口 " + incomingInterface);

        // ========== 1. 自学习过程 ==========
        String src = frame.getSrc();
        if (!forwardingTable.containsKey(src)) {
            // 转发表无该源地址 → 新增条目
            forwardingTable.put(src, new TableEntry(src, incomingInterface));
            System.out.println("网桥 " + name + " 自学习：新增条目 <" + src + ", 接口" + incomingInterface + ">");
        } else {
            // 转发表有该源地址 → 更新接口或时间
            TableEntry entry = forwardingTable.get(src);
            if (entry.getInterfaceId() != incomingInterface) {
                // 接口变化 → 替换条目
                forwardingTable.put(src, new TableEntry(src, incomingInterface));
                System.out.println("网桥 " + name + " 自学习：更新条目 <" + src + ", 接口" + incomingInterface + ">");
            } else {
                // 接口未变 → 刷新时间（模拟老化机制）
                entry.updateTime();
                System.out.println("网桥 " + name + " 自学习：刷新条目 <" + src + "> 的时间");
            }
        }

        // 打印当前转发表（展示变化）
        printForwardingTable();

        // ========== 2. 转发过程 ==========
        String dst = frame.getDest();
        if (forwardingTable.containsKey(dst)) {
            // 转发表有目的地址 → 按条目转发
            TableEntry dstEntry = forwardingTable.get(dst);
            int dstInterface = dstEntry.getInterfaceId();
            if (dstInterface == incomingInterface) {
                // 目的接口与进入接口相同 → 丢弃帧
                System.out.println("网桥 " + name + "：目的地址 " + dst + " 对应接口与进入接口相同，丢弃帧");
            } else {
                // 从对应接口转发
                System.out.println("网桥 " + name + "：从接口 " + dstInterface + " 转发帧到 " + dst);
            }
        } else {
            // 转发表无目的地址 → 泛洪（所有非进入接口转发）
            System.out.println("网桥 " + name + "：转发表无目的地址 " + dst + "，执行泛洪");
            for (int iface : interfaces) {
                if (iface != incomingInterface) {
                    System.out.println("网桥 " + name + "：从接口 " + iface + " 转发帧");
                }
            }
        }
    }

    // 打印当前转发表内容
    public void printForwardingTable() {
        System.out.println("网桥 " + name + " 当前转发表：");
        for (Map.Entry<String, TableEntry> entry : forwardingTable.entrySet()) {
            System.out.println("  地址: " + entry.getKey() + "，接口: " + entry.getValue().getInterfaceId() + "，时间: " + entry.getValue().getTime());
        }
    }

    public Map<String, TableEntry> getForwardingTable() {
        return forwardingTable;
    }
}