package dp;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/10/8 19:20
 */
public class Aura {
    // 力扣  53  极高
    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];
        int cur = nums[0];
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            max = Math.max(max, cur);
        }
        return max;
    }

    //    爬楼梯
    public int climbStairs(int n) {
        if (n == 0 || n == 1 || n == 2) {
            return n;
        }
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // 力扣 198 打家劫舍 高
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1]; // dp[i] 表示第i个房子的获得的最大金额
        dp[0] = 0;
        dp[1] = nums[0];
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i - 1]);
        }
        return dp[n];
    }

    //    力扣 121 高
    public int maxProfit(int[] prices) {
        int cur = prices[0];
        int max = 0;
        for (int price : prices) {
            if (cur > price) {
                cur = price;
            } else {
                max = Math.max(max, price - cur);
            }
        }
        return max;
    }

    public boolean canPartition(int[] nums) {
        int total = 0;
        int max = nums[0];
        for (int num : nums) {
            total += num;
            if (num > max) {
                max = num;
            }
        }
        if (total % 2 == 1) return false;
        int target = total / 2;
        if (max > target) return false;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int i = target; i >= num; i--) {
                if (dp[i - num]) {
                    dp[i] = true;
                }
                if (dp[target]) {
                    return true;
                }
            }
        }
        return false;
    }

    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        // 边界条件1：target的绝对值超过sum，无解
        if (Math.abs(target) > sum) {
            return 0;
        }
        // 边界条件2：(target + sum)必须为偶数，否则p不是整数，无解
        if ((target + sum) % 2 != 0) {
            return 0;
        }

        int n = (target + sum) / 2;
        // 边界条件3：n为负数时，无解（因为p不能为负）
        if (n < 0) {
            return 0;
        }

        int[] dp = new int[n + 1];
        dp[0] = 1; // 凑出和为0的方案数：不选任何数

        for (int num : nums) {
            // 0-1背包：倒序遍历，避免重复选
            for (int i = n; i >= num; i--) {
                dp[i] += dp[i - num];
            }
        }

        return dp[n];
    }
}

