package demo2;

import java.util.Scanner;

public class LongestCommonSubsequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 用户输入两个序列
        System.out.print("请输入第一个序列 X: ");
        String X = scanner.nextLine();
        System.out.print("请输入第二个序列 Y: ");
        String Y = scanner.nextLine();

        // 调用动态规划求解
        String lcs = findLCS(X, Y);
        System.out.println("最长公共子序列: " + lcs);

        scanner.close();
    }

    public static String findLCS(String X, String Y) {
        int m = X.length();
        int n = Y.length();

        // 定义dp数组和方向数组
        int[][] c = new int[m + 1][n + 1];  // 存储子问题的最优值
        int[][] b = new int[m + 1][n + 1];  // 存储构造解的方向（1:左上，2:上，3:左）

        // 填充dp表
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    c[i][j] = c[i - 1][j - 1] + 1;
                    b[i][j] = 1;  // 左上
                } else if (c[i - 1][j] >= c[i][j - 1]) {
                    c[i][j] = c[i - 1][j];
                    b[i][j] = 2;  // 上
                } else {
                    c[i][j] = c[i][j - 1];
                    b[i][j] = 3;  // 左
                }
            }
        }

        // 回溯构造LCS
        return constructLCS(X, b, m, n);
    }

    public static String constructLCS(String X, int[][] b, int i, int j) {
        StringBuilder lcs = new StringBuilder();
        while (i > 0 && j > 0) {
            if (b[i][j] == 1) {  // 左上
                lcs.insert(0, X.charAt(i - 1));
                i--;
                j--;
            } else if (b[i][j] == 2) {  // 上
                i--;
            } else {  // 左
                j--;
            }
        }
        return lcs.toString();
    }
}