package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/8 10:42
 */
public class Day36 {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        String s = in.sval;
        int[] dp = new int[s.length()]; // 前n个字符能产生多少个abb语句
        for (int i = 0; i < 3; i++) {
            dp[i] = 0;
        }

    }
}

