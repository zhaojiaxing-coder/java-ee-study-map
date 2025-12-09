package bit;

import java.util.Arrays;
import java.util.Scanner;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/9 20:22
 */
public class Day39 {
    // todo : 第二题

//    public static void main(String[] args) throws IOException {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        PrintWriter out = new PrintWriter(System.out);
//        String line;
//        int[] nums = new int[26];
//        while ((line = br.readLine()) != null) {
//            for (char ch : line.toCharArray()) {
//                if (Character.isLowerCase(ch)) {
//                    int index = ch - 'a';
//                    nums[index]++;
//                }
//            }
//        }
//        int max = 0;
//        char digit = '0';
//        for (int i = 0; i < 26; i++) {
//            if (max < nums[i]) {
//                max = nums[i];
//                digit = (char) ('a' + i);
//            }
//        }
//        out.println(digit);
//        out.close();
//    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] dp = new int[n + 1]; // 定义：和为 i 的平方数的最小数量是 dp[i]
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= n; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }
        System.out.println(dp[n]);
    }
}

