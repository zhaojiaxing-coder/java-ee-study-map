package demo4;

import java.util.*;

public class BankersAlgorithm {
    static int[][] max, allocation, need;
    static int[] available;
    static int n, m;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("输入进程数 n：");
        n = sc.nextInt();
        System.out.print("输入资源种类数 m：");
        m = sc.nextInt();

        max = new int[n][m];
        allocation = new int[n][m];
        need = new int[n][m];
        available = new int[m];

        // 输入 Max 矩阵
        System.out.println("输入每个进程的最大需求 Max：");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                max[i][j] = sc.nextInt();

        // 输入 Allocation 矩阵
        System.out.println("输入每个进程当前分配 Allocation：");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                allocation[i][j] = sc.nextInt();

        // 输入 Available 向量
        System.out.println("输入系统可用资源 Available：");
        for (int j = 0; j < m; j++)
            available[j] = sc.nextInt();

        // 计算 Need 矩阵
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                need[i][j] = max[i][j] - allocation[i][j];

        // 执行安全性检测
        if (isSafe()) {
            System.out.println("系统处于安全状态！");
        } else {
            System.out.println("系统不安全！");
        }
    }

    // 银行家算法的安全性检测
    static boolean isSafe() {
        int[] work = Arrays.copyOf(available, m); // 工作向量初始化为 Available
        boolean[] finish = new boolean[n];
        List<Integer> safeSequence = new ArrayList<>();

        while (true) {
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (!finish[i]) {
                    boolean canAllocate = true;
                    for (int j = 0; j < m; j++) {
                        if (need[i][j] > work[j]) {
                            canAllocate = false;
                            break;
                        }
                    }

                    // 满足需求，可完成
                    if (canAllocate) {
                        for (int j = 0; j < m; j++) work[j] += allocation[i][j];
                        finish[i] = true;
                        safeSequence.add(i);
                        found = true;
                    }
                }
            }
            if (!found) break;
        }

        // 所有进程都能完成，则安全
        if (safeSequence.size() == n) {
            System.out.println("安全序列为：" + safeSequence);
            return true;
        }
        return false;
    }
}
