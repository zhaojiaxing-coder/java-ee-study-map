package day24;

import java.io.*;
import java.util.HashSet;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/11/2 18:34
 */
public class Day19 {
//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//        in.nextToken();
//        int n = (int) in.nval;
//        in.nextToken();
//        long x = (long) in.nval; // 初始战斗力
//        while (n-- > 0) {
//            in.nextToken();
//            int t = (int) in.nval; // 怪物战斗力
//            if (x >= t) {
//                x += t;
//            } else {
//                x += gcd(x, t);
//            }
//        }
//        out.println(x);
//        out.close();
//    }

    public static long gcd(long a, int b) {
        while (b != 0) {
            int temp = b;
            b = (int) (a % b);
            a = temp;
        }
        return a;
    }

    /**
     * @param grid int整型二维数组
     * @return int整型
     */
    public int maxValue(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + grid[i - 1][j - 1];
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);
        in.nextToken();
        int t = (int) in.nval;
        while (t-- > 0) {
            in.nextToken();
            int n = (int) in.nval; // 字符串长度
            String[] s = new String[n];
            for (int i = 0; i < n; i++) {
                in.nextToken();
                s[i] = in.sval;
            }
            int left = 0, right = s.length - 1;
            boolean isForm = true;
            while (right > left) {
                if (!hasCommonChar(s[left], s[right])) {
                    isForm = false;
                    break;
                }
                left++;
                right--;
            }
            out.println(isForm ? "Yes" : "No");
            out.close();
        }
        out.close();
    }

    private static boolean hasCommonChar(String s1, String s2) {
        HashSet<Character> set = new HashSet<>();
        for (char c : s1.toCharArray()) {
            set.add(c);
        }
        for (int i = 0; i < s2.length(); i++) {
            if (set.contains(s2.charAt(i))) {
                return true;
            }
        }
        return false;
    }


    public void sortColors(int[] nums) {
        // 荷兰国旗问题
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++);
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid++, high--);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

