package bit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/20 18:54
 */
public class Day48 {
//    public static void main(String[] args) throws IOException {
//        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
//        PrintWriter out = new PrintWriter(System.out);
//
//        in.nextToken();
//        int n = (int) in.nval;
//        in.nextToken();
//        int m = (int) in.nval;
//
//        long sumKnown = 0;
//        // 累加已知分数
//        for (int i = 0; i < n - m; i++) {
//            in.nextToken();
//            sumKnown += (int) in.nval;
//        }
//
//        // 最小和：隐藏的m个分数都取1；最大和：隐藏的m个分数都取5
//        long sumMin = sumKnown + (long) m;
//        long sumMax = sumKnown + m * 5L;
//
//        // 浮点除法计算平均分，并格式化输出（保留5位小数）
//        double avgMin = (double) sumMin / n;
//        double avgMax = (double) sumMax / n;
//        out.printf("%.5f %.5f\n", avgMin, avgMax);
//
//        out.close();
//    }

    /**
     * 栈排序
     *
     * @param nums int整型一维数组 描述入栈顺序
     * @return int整型一维数组
     */
    public int[] solve(int[] nums) {
        int n = nums.length;
        int[] maxSuffix = new int[n + 1]; // 后缀最大值数组
        maxSuffix[n] = -1;
        for (int i = n - 1; i >= 0; i--) {
            maxSuffix[i] = Math.max(maxSuffix[i + 1], nums[i]);
        }
        Stack<Integer> stack = new Stack<>();
        ArrayList<Integer> ret = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            stack.push(nums[i]);
            while (!stack.isEmpty() && stack.peek() >= maxSuffix[i + 1]) {
                ret.add(stack.pop());
            }
        }
        int[] result = new int[ret.size()];
        for (int i = 0; i < ret.size(); i++) {
            result[i] = ret.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong(); // k的范围是1e12，必须用long
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        sc.close();

        Arrays.sort(nums);
        long[] prefix = new long[n + 1]; // 前缀和数组
        for (int i = 1; i <= n; i++) {
            // sum(a[l...r]) = prefix[r+1] - prefix[l] 包含两端
            prefix[i] = prefix[i - 1] + nums[i - 1];
        }

    }


}

