package day21;

import java.io.*;
import java.util.Arrays;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/10/31 19:28
 */
public class Day18 {
    public String compressString(String s) {
        if (s.isEmpty()) {
            return "";
        }
        int i = 0;
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        while (i < n) {
            char ch = s.charAt(i);
            int count = 1;
            while (i + 1 < n && s.charAt(i + 1) == ch) {
                count++;
                i++;
            }
            sb.append(ch);
            if (count > 1) {
                sb.append(count);
            }
            i++;
        }
        return sb.toString();
    }

    public int compress(char[] chars) {
        int n = chars.length;
        if (n == 0) return 0;

        int i = 0;
        int write = 0;
        while (i < n) {
            char ch = chars[i];
            int cur = 1;
            while (i + 1 < n && chars[i + 1] == ch) {
                cur++;
                i++;
            }
            chars[write++] = ch;
            if (cur > 1) {
                String countStr = Integer.toString(cur);
                for (char c : countStr.toCharArray()) {
                    chars[write++] = c;
                }
            }
            i++;
        }
        return write;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int n = (int) in.nval;
        in.nextToken();
        int k = (int) in.nval;
        int[] sour = new int[n]; // 酸
        int[] sweet = new int[n]; // 甜
        for (int i = 0; i < n; i++) {
            in.nextToken();
            sour[i] = (int) in.nval;
        }
        for (int i = 0; i < n; i++) {
            in.nextToken();
            sweet[i] = (int) in.nval;
        }
        Orange[] oranges = new Orange[n];
        for (int i = 0; i < n; i++) {
            oranges[i] = new Orange(sour[i], sweet[i]);
        }
        Arrays.sort(oranges, (a, b) -> {
            if (a.sweet != b.sweet) {
                return Integer.compare(b.sweet, a.sweet);
            } else {
                return Integer.compare(a.sour, b.sour);
            }
        });
        long maxSweet = 0;
        long minSour = 0;
        for (int i = 0; i < k; i++) {
            maxSweet += oranges[i].sweet;
            minSour += oranges[i].sour;
        }
        out.print(minSour + " " + maxSweet);
        out.close();
    }

    static class Orange {
        int sour;
        int sweet;

        public Orange(int a, int b) {
            this.sour = a;
            this.sweet = b;
        }
    }

    /**
     * 计算01背包问题的结果
     *
     * @param V  int整型 背包的体积
     * @param n  int整型 物品的个数
     * @param vw int整型二维数组 第一维度为n,第二维度为2的二维数组,vw[i][0],vw[i][1]分别描述i+1个物品的vi,wi
     * @return int整型
     */
    public int knapsack(int V, int n, int[][] vw) {
        int[][] dp = new int[n + 1][V + 1]; // 前i个物品放入容量为j的背包的最大价值
        for (int i = 1; i <= n; i++) {
            // 体积与价值
            int v = vw[i - 1][0];
            int w = vw[i - 1][1];
            for (int j = 1; j <= V; j++) {
                if (j >= v) {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - v] + w);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][V];
    }
}

