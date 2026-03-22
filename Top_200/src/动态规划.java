import java.util.*;

public class 动态规划 {


    public static class 题53_最大子数组和 {
        /**
         * 53. 最大子数组和
         * 力扣链接：<a href="https://leetcode.cn/problems/maximum-subarray/">53. 最大子数组和</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public int maxSubArray(int[] nums) {
            return 0;
        }
    }


    /**
     * 72. 编辑距离
     * 力扣链接：<a href="https://leetcode.cn/problems/edit-distance/">72. 编辑距离</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int minDistance(String word1, String word2) {
        return 0;
    }


    /**
     * 300. 最长上升子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-increasing-subsequence/">300. 最长上升子序列</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：LIS 面试通常先说 O(n^2) 的经典 DP，再补上 O(n log n) 的二分优化。优化版并不是在真的构造序列，而是在维护不同长度递增子序列的最小结尾。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int lengthOfLIS(int[] nums) {
        return 0;
    }


    /**
     * 1250. 最长公共子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-common-subsequence/">1250. 最长公共子序列</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int longestCommonSubsequence(String text1, String text2) {
        return 0;
    }


    /**
     * 322. 零钱兑换
     * 力扣链接：<a href="https://leetcode.cn/problems/coin-change/">322. 零钱兑换</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：零钱兑换题先把状态定义清楚：一个是最少硬币数，一个是组合总数。面试里最常问的其实是遍历顺序为什么不同，以及这两题为什么不能套同一个模板。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int coinChange(int[] coins, int amount) {
        return 0;
    }


    /**
     * 70. 爬楼梯
     * 力扣链接：<a href="https://leetcode.cn/problems/climbing-stairs/">70. 爬楼梯</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int climbStairs(int n) {
        return 0;
    }


    /**
     * 64. 最小路径和
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-path-sum/">64. 最小路径和</a>
     * 题型标签：栈、模拟
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int minPathSum(int[][] grid) {
        return 0;
    }


    /**
     * 221. 最大正方形
     * 力扣链接：<a href="https://leetcode.cn/problems/maximal-square/">221. 最大正方形</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int maximalSquare(char[][] matrix) {
        return 0;
    }


    /**
     * 152. 乘积最大子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-product-subarray/">152. 乘积最大子数组</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int maxProduct(int[] nums) {
        return 0;
    }


    /**
     * 62. 不同路径
     * 力扣链接：<a href="https://leetcode.cn/problems/unique-paths/">62. 不同路径</a>
     * 题型标签：栈、模拟
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int uniquePaths(int m, int n) {
        return 0;
    }


    public static class 题198_打家劫舍 {
        /**
         * 198. 打家劫舍
         * 力扣链接：<a href="https://leetcode.cn/problems/house-robber/">198. 打家劫舍</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：打家劫舍类题的核心都是把选择拆成“偷当前”与“不偷当前”两种来源。先把状态含义说清楚，再决定是线性转移还是把环拆成两条线性子问题。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public int rob(int[] nums) {
            return 0;
        }
    }


    /**
     * 139. 单词拆分
     * 力扣链接：<a href="https://leetcode.cn/problems/word-break/">139. 单词拆分</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        return false;
    }


    /**
     * 718. 最长重复子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-length-of-repeated-subarray/">718. 最长重复子数组</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int findLength(int[] nums1, int[] nums2) {
        return 0;
    }


    /**
     * 518. 零钱兑换 II
     * 力扣链接：<a href="https://leetcode.cn/problems/coin-change-ii/">518. 零钱兑换 II</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：零钱兑换题先把状态定义清楚：一个是最少硬币数，一个是组合总数。面试里最常问的其实是遍历顺序为什么不同，以及这两题为什么不能套同一个模板。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int change(int amount, int[] coins) {
        return 0;
    }


    /**
     * 91. 解码方法
     * 力扣链接：<a href="https://leetcode.cn/problems/decode-ways/">91. 解码方法</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int numDecodings(String s) {
        return 0;
    }


    public static class 题100304_连续子数组的最大和 {
        /**
         * 100304. 连续子数组的最大和
         * 力扣链接：<a href="https://leetcode.cn/problems/lian-xu-zi-shu-zu-de-zui-da-he-lcof/">100304. 连续子数组的最大和</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public int maxSubArray(int[] nums) {
            return 0;
        }
    }


    public static class 题213_打家劫舍II {
        /**
         * 213. 打家劫舍 II
         * 力扣链接：<a href="https://leetcode.cn/problems/house-robber-ii/">213. 打家劫舍 II</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：打家劫舍类题的核心都是把选择拆成“偷当前”与“不偷当前”两种来源。先把状态含义说清楚，再决定是线性转移还是把环拆成两条线性子问题。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public int rob(int[] nums) {
            return 0;
        }
    }


    /**
     * 100274. 斐波那契数列
     * 力扣链接：<a href="https://leetcode.cn/problems/fei-bo-na-qi-shu-lie-lcof/">100274. 斐波那契数列</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int fib(int n) {
        return 0;
    }


    /**
     * 100277. 青蛙跳台阶问题
     * 力扣链接：<a href="https://leetcode.cn/problems/qing-wa-tiao-tai-jie-wen-ti-lcof/">100277. 青蛙跳台阶问题</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int numWays(int n) {
        return 0;
    }


    /**
     * 516. 最长回文子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-palindromic-subsequence/">516. 最长回文子序列</a>
     * 题型标签：字符串、双指针
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int longestPalindromeSubseq(String s) {
        return 0;
    }


    /**
     * 120. 三角形最小路径和
     * 力扣链接：<a href="https://leetcode.cn/problems/triangle/">120. 三角形最小路径和</a>
     * 题型标签：栈、模拟
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        return 0;
    }


    public static class 题44_通配符匹配 {
        /**
         * 44. 通配符匹配
         * 力扣链接：<a href="https://leetcode.cn/problems/wildcard-matching/">44. 通配符匹配</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public boolean isMatch(String s, String p) {
            return false;
        }
    }


    /**
     * 97. 交错字符串
     * 力扣链接：<a href="https://leetcode.cn/problems/interleaving-string/">97. 交错字符串</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public boolean isInterleave(String s1, String s2, String s3) {
        return false;
    }


    /**
     * 416. 分割等和子集
     * 力扣链接：<a href="https://leetcode.cn/problems/partition-equal-subset-sum/">416. 分割等和子集</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public boolean canPartition(int[] nums) {
        return false;
    }


    /**
     * 923. 鸡蛋掉落
     * 力扣链接：<a href="https://leetcode.cn/problems/super-egg-drop/">923. 鸡蛋掉落</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：鸡蛋掉落直接按楼层和鸡蛋数做 DP 很难优化。更适合面试的解释是反过来定义：给定操作次数和鸡蛋数，最多能确认多少层，这样转移就会非常顺。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int superEggDrop(int k, int n) {
        return 0;
    }


    /**
     * 63. 不同路径 II
     * 力扣链接：<a href="https://leetcode.cn/problems/unique-paths-ii/">63. 不同路径 II</a>
     * 题型标签：栈、模拟
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return 0;
    }


    /**
     * 279. 完全平方数
     * 力扣链接：<a href="https://leetcode.cn/problems/perfect-squares/">279. 完全平方数</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int numSquares(int n) {
        return 0;
    }


    /**
     * 264. 丑数 II
     * 力扣链接：<a href="https://leetcode.cn/problems/ugly-number-ii/">264. 丑数 II</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int nthUglyNumber(int n) {
        return 0;
    }


    /**
     * 673. 最长递增子序列的个数
     * 力扣链接：<a href="https://leetcode.cn/problems/number-of-longest-increasing-subsequence/">673. 最长递增子序列的个数</a>
     * 题型标签：动态规划、状态转移
     * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
     * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
     * Tips：先定义状态，再谈优化。
     */
    public int findNumberOfLIS(int[] nums) {
        return 0;
    }


    public static class 题10_正则表达式匹配 {
        /**
         * 10. 正则表达式匹配
         * 力扣链接：<a href="https://leetcode.cn/problems/regular-expression-matching/">10. 正则表达式匹配</a>
         * 题型标签：动态规划、状态转移
         * 核心思路：动态规划先定义状态，再说明转移来自哪些更小子问题。初始化、遍历顺序以及是否可以滚动优化，往往比把代码敲出来更能体现理解深度。
         * 面试关注点：状态定义是否足够、初始化是否漏掉特殊值、滚动优化后是否仍保持语义正确。
         * Tips：先定义状态，再谈优化。
         */
        public boolean isMatch(String s, String p) {
            return false;
        }
    }
}
