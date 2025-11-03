package day26;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/3 19:50
 */
public class Day20 {
//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int a = (int) in.nval;
//        in.nextToken();
//        int h = (int) in.nval;
//        in.nextToken();
//        int b = (int) in.nval;
//        in.nextToken();
//        int k = (int) in.nval;
//        long ret = 0;
//        int n = Math.min(k / a, h / b); // 最多的次数
//        ret += (long) (a + b) * n;
//        int GX = k - n * a; // 光剩余
//        int DX = h - n * b; // 对立剩余
//        if (GX <= 0 && DX <= 0) {
//            out.println(ret);
//        } else if (GX > 0 && DX > 0) {
//            GX -= a;
//            DX -= b;
//            if (GX <= 0 && DX <= 0) {
//                ret += (long) (a + b);
//                out.println(ret);
//            } else {
//                long remain = (GX > 0) ? 10L * b : 10L * a;
//                ret += (remain + (a + b));
//                out.println(ret);
//            }
//        } else {
//            long remain = (GX > 0) ? 10L * b : 10L * a;
//            ret += remain;
//            out.println(ret);
//        }
//
//        out.close();
//    }

//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        int[] nums = new int[n];
//        for (int i = 0; i < n; i++) {
//            in.nextToken();
//            nums[i] = (int) in.nval;
//        }
//        long cur = nums[0];
//        long max = nums[0];
//        for (int i = 1; i < n; i++) {
//            cur = Math.max(nums[i], cur + nums[i]);
//            max = Math.max(max, cur);
//        }
//        out.println(max);
//        out.close();
//    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        String s = br.readLine();
        if (!isPalindrome(s)) {
            out.println(s.length());
        } else {
            if (allCharsSame(s)) {
                out.println(0);
            } else {
                out.println(s.length() - 1);
            }
        }
        out.close();
    }

    // 判断字符串是否为回文
    private static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (r > l) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    // 判断所有字符是否相同
    private static boolean allCharsSame(String s) {
        for (int i = 1; i < s.length(); i++) {
            char first = s.charAt(0);
            if (s.charAt(i) != first) {
                return false;
            }
        }
        return true;
    }
}

