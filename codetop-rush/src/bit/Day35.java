package bit;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/27 21:40
 */
public class Day35 {
    static List<List<Integer>> ret = new ArrayList<>();
    static List<Integer> path = new ArrayList<>();

//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        in.nextToken();
//        int m = (int) in.nval;
//        // 关键：全局变量在每次回溯前要清空（避免多组测试时残留数据）
//        ret.clear();
//        path.clear();
//        NMdfs(1, 0, n, m);
//        // 输出结果（按题目要求，元素间空格分隔）
//        for (List<Integer> combo : ret) {
//            for (int i = 0; i < combo.size(); i++) {
//                if (i > 0) out.print(" ");
//                out.print(combo.get(i));
//            }
//            out.println();
//        }
//        out.flush(); // PrintWriter需手动刷新，否则输出不显示
//    }
//
//    private static void NMdfs(int start, int sum, int n, int m) {
//        if (sum == m) {
//            ret.add(new ArrayList<>(path));
//            return;
//        }
//        if (sum > m || start > n) {
//            return;
//        }
//        for (int i = start; i <= n; i++) {
//            path.add(i);
//            sum += i;
//            NMdfs(i + 1, sum, n, m);
//            sum -= i;
//            path.remove(path.size() - 1);
//        }
//    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        String s1 = in.sval;
        in.nextToken();
        String s2 = in.sval;
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int i = 0; i <= n; i++) {
            dp[0][i] = i;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1])) + 1;
                }
            }
        }
        out.println(dp[m][n]);
        out.close();
    }

}

