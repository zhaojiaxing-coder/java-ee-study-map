package bit;

import java.io.*;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/11 20:10
 */
public class Day41 {
//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        long[] nums = new long[n];
//        for (int i = 0; i < n; i++) {
//            in.nextToken();
//            nums[i] = (int) in.nval;
//        }
//        long[] dp = new long[n + 1]; // 前i个能凑出的最大的饱腹度
//        for (int i = 3; i <= n; i++) {
//            long choose = dp[i - 3] + nums[i - 2];
//            long notChoose = dp[i - 1];
//            dp[i] = Math.max(choose, notChoose);
//        }
//        out.println(dp[n]);
//        out.close();
//    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int n = (int) in.nval;
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) {
            in.nextToken();
            nums[i] = (int) in.nval;
        }
        // 3. BFS核心初始化
        int[] dist = new int[n + 1]; // dist[1~n]：记录到每个浮块的最短时间，1-based
        for (int i = 0; i <= n; i++) {
            dist[i] = -1; // -1表示未访问
        }
        Queue<Integer> queue = new LinkedList<>(); // BFS队列：存当前可访问的浮块编号
        dist[1] = 0; // 起点1号浮块，时间为0
        queue.offer(1); // 起点入队

        // 4. BFS主循环 + 双指针定传送范围
        while (!queue.isEmpty()) {
            int curr = queue.poll(); // 取出当前浮块

            // 终止条件：首次到达终点n，直接输出时间（BFS层级遍历，首次到达即最短）
            if (curr == n) {
                out.println(dist[curr]);
                out.flush();
                out.close();
                return;
            }

            long step = nums[curr - 1]; // 当前浮块的传送值（curr是1-based，nums是0-based）
            int left, right; // 双指针：定传送范围的左右边界

            if (step > 0) {
                // 正数传送：curr+1 ~ min(curr+step, n)
                left = curr + 1;
                right = Math.min(curr + (int) step, n);
            } else if (step < 0) {
                // 负数传送：max(curr+step, 1) ~ curr-1
                left = Math.max(curr + (int) step, 1);
                right = curr - 1;
            } else {
                // step=0：无法传送，跳过当前浮块
                continue;
            }

            // 遍历双指针确定的传送范围（只处理未访问的浮块）
            for (int next = left; next <= right; next++) {
                if (dist[next] == -1) { // 未访问过，更新时间并入队
                    dist[next] = dist[curr] + 1; // 时间+1秒
                    queue.offer(next);
                }
            }
        }

        // 5. 队列遍历完仍未到终点，输出-1
        out.println(-1);
        out.flush();
        out.close();
    }
}

