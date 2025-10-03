import java.util.Arrays;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/9/27 11:49
 */
public class T {
    public boolean wiggleMaxLength(int[] nums) {
        if (nums.length < 2) {
            return true;  // 长度小于2，直接认为可以形成摆动序列
        }

        // 两个状态：up 表示上升，down 表示下降
        boolean up = false, down = false;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                // 如果当前元素大于前一个元素，说明是上升
                if (!up) {
                    up = true;
                    down = false; // 重置下降状态
                }
            } else if (nums[i] < nums[i - 1]) {
                // 如果当前元素小于前一个元素，说明是下降
                if (!down) {
                    down = true;
                    up = false;  // 重置上升状态
                }
            }
        }

        // 如果存在交替变化，返回 true，否则返回 false
        return up || down;
    }

    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }

        int n = ratings.length;
        int[] candies = new int[n];

        // 每个学生至少一个糖果
        Arrays.fill(candies, 1);

        // 从左到右遍历
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // 从右到左遍历
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        // 计算总糖果数
        int totalCandies = 0;
        for (int candy : candies) {
            totalCandies += candy;
        }

        return totalCandies;
    }



    public static void main(String[] args) {
        int [] nums = {1, 0, 2, 1, 3};
        Arrays.stream(nums).sum();
        T t = new T();
        System.out.println(t.candy(nums));

    }
}

