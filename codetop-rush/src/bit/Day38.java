package bit;

import java.io.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/8 20:32
 */
public class Day38 {
    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        PrintWriter out = new PrintWriter(System.out);

        // 读入n
        in.nextToken();
        int n = (int) in.nval;

        // 读入原始数组（不能排序！）
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            in.nextToken();
            nums[i] = (int) in.nval;
        }

        // 预处理：每个位置x（下标x-1）对应的 最大值maxVal[x]、次大值secVal[x]
        int[] maxVal = new int[n + 1]; // maxVal[x]表示前x个元素的最大值
        int[] secVal = new int[n + 1]; // secVal[x]表示前x个元素的次大值
        maxVal[1] = nums[0];
        secVal[1] = Integer.MIN_VALUE; // 前1个元素没有次大值，后续会更新

        for (int x = 2; x <= n; x++) {
            int curr = nums[x - 1]; // 当前新加入的元素（前x个的最后一个）
            int prevMax = maxVal[x - 1];
            int prevSec = secVal[x - 1];

            if (curr > prevMax) {
                // 新元素是新的最大值，原来的最大值变成次大值
                maxVal[x] = curr;
                secVal[x] = prevMax;
            } else if (curr == prevMax) {
                // 新元素等于当前最大值，次大值也更新为最大值（题目要求）
                maxVal[x] = prevMax;
                secVal[x] = prevMax;
            } else {
                // 新元素不超过最大值，比较是否大于次大值
                maxVal[x] = prevMax;
                secVal[x] = Math.max(prevSec, curr);
            }
        }

        // 处理查询
        in.nextToken();
        int q = (int) in.nval;
        while (q-- > 0) {
            in.nextToken();
            int x = (int) in.nval;
            out.println(secVal[x]);
        }

        out.close();
    }
}


