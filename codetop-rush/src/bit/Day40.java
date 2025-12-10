package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/10 19:13
 */
public class Day40 {
    // todo : 第二题 图论, 第三题 动态规划
//    public static void main(String[] args) throws IOException {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        PrintWriter out = new PrintWriter(System.out);
//        String s = br.readLine();
//        char[] arrs = s.toCharArray();
//        int minOps = Integer.MAX_VALUE;
//        for (int taget = 0; taget < 26; taget++) {
//            int total = 0;
//            for (char ch : arrs) {
//                int cur = ch - 'a';
//                int diff = Math.abs(cur - taget);
//                total += Math.min(diff, 26 - diff);
//            }
//            if (total < minOps){
//                minOps = total;
//            }
//        }
//        out.println(minOps);
//        out.close();
//    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int n = (int) in.nval;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            in.nextToken();
            nums[i] = (int) in.nval;
        }

    }


}

