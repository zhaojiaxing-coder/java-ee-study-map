package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/24 19:33
 */
public class Day32 {

//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        String s = String.valueOf((int) in.nval);
//        StringBuilder sb = new StringBuilder(s);
//        String string = sb.reverse().deleteCharAt(0).toString();
//        String reverseS = s + string;
//        long reverNum = Long.parseLong(reverseS);
//        out.println(isPrime(reverNum) ? "prime" : "noprime");
//        out.close();
//    }

    private static boolean isPrime(long n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        int[][] nums = new int[n][2];
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < 2; j++) {
//                in.nextToken();
//                nums[i][j] = (int) in.nval;
//            }
//        }
//        Arrays.sort(nums, Comparator.comparingInt(a -> a[1]));
//        int count = 1;
//        int prevEnd = nums[0][1];
//        for (int i = 1; i < nums.length; i++) {
//            if (nums[i][0] >= prevEnd) {
//                count++;
//                prevEnd = nums[i][1];
//            } else {
//                prevEnd = Math.min(prevEnd, nums[i][1]);
//            }
//        }
//        out.println(count);
//        out.close();
//    }

//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        in.nextToken();
//        int k = (int) in.nval;
//        in.nextToken();
//        int d = (int) in.nval;
//        int[] nums = new int[n];
//        for (int i = 0; i < n; i++) {
//            in.nextToken();
//            nums[i] = (int) in.nval;
//        }
//        Arrays.sort(nums);
//        long sum = 1;
//        if (k % 2 == 0) {
//            for (int i = n - 1; i > n - k - 1; i--) {
//                sum *= nums[i];
//            }
//            long minus = 1;
//            for (int i = 0; i < k; i++) {
//                minus += nums[i];
//            }
//            sum = Math.max(sum, minus);
//        } else {
//            for (int i = n - 1; i > n - k - 1; i--) {
//                sum *= nums[i];
//            }
//            int count = 0; // 统计负数的能有多少个偶数次
//            int cur = 1;
//            int prevPoint = 0;
//            while (prevPoint < k) {
//                if (nums[prevPoint] >= 0) {
//                    break;
//                }
//                count++;
//                cur *= nums[prevPoint];
//            }
//            if (count % 2 != 0) {
//                cur /= nums[prevPoint - 1];
//            }
//            for (int i = n - 1; i > n - 1 - count; i) {
//                cur *= nums[i];
//            }
//            sum = Math.max(sum, cur);
//        }
//
//        out.println(sum);
//        out.close();
//    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int T = (int) in.nval;
        while (T-- > 0) {
            in.nextToken();
            long n = (long) in.nval; // 人数
            in.nextToken();
            long a = (long) in.nval; // 双人船
            in.nextToken();
            long b = (long) in.nval; // 三人船
            long ret = 0;
            if (n <= 2) {
                ret = Math.min(a, b);
                out.println(ret);
                continue;
            }
            if (a * 3 <= b * 2) {
                ret += (n / 2) * a;
                n %= 2;
                if (n == 1) {
                    ret += Math.min(Math.min(a, b), b - a);
                }
                out.println(ret);
            } else {
                // 三人船便宜
                ret += (n / 3) * b;
                n %= 3;
                if (n == 1) {
                    ret += Math.min(Math.min(a, b), 2 * a - b);
                } else if (n == 2) {
                    ret += Math.min(Math.min(a, b), 3 * a - b);
                }
                out.println(ret);
            }
        }
        out.close();
    }

}

