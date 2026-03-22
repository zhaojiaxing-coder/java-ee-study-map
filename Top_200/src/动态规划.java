import java.util.*;

/**
 * 刷题定位：从线性 DP 到背包、序列、字符串和困难状态设计。
 * 本章刷题顺序：线性入门 -> 路径型 -> 背包型 -> 序列型 -> 字符串型 -> 困难状态设计。
 */
public class 动态规划 {

    // 线性 DP 入门

    /**
     * 100274. 斐波那契数列
     * 力扣链接：<a href="https://leetcode.cn/problems/fei-bo-na-qi-shu-lie-lcof/">100274. 斐波那契数列</a>
     * 考察频率：36
     * 核心思路：这是线性 DP 的最入门母题。状态只依赖前两项，因此重点不在转移多复杂，而在于你能否把初始化和滚动优化讲清楚。
     * 面试关注点：初始状态写在哪、滚动变量更新顺序会不会覆盖旧值、n 很小时是否单独处理。
     * Tips：母题先把 `dp[0]`、`dp[1]` 定死。
     */
    public int fib(int n) {
        return 0;
    }

    /**
     * 70. 爬楼梯
     * 力扣链接：<a href="https://leetcode.cn/problems/climbing-stairs/">70. 爬楼梯</a>
     * 考察频率：128
     * 核心思路：这类题本质都是“最后一步从哪来”。一旦把最后一步拆成 1 级和 2 级，就会自然得到和斐波那契几乎一样的转移。
     * 面试关注点：初始状态写在哪、滚动变量更新顺序会不会覆盖旧值、n 很小时是否单独处理。
     * Tips：最后一步只可能跨 1 阶或 2 阶。
     */
    public int climbStairs(int n) {
        return 0;
    }

    /**
     * 100277. 青蛙跳台阶问题
     * 力扣链接：<a href="https://leetcode.cn/problems/qing-wa-tiao-tai-jie-wen-ti-lcof/">100277. 青蛙跳台阶问题</a>
     * 考察频率：36
     * 核心思路：这类题本质都是“最后一步从哪来”。一旦把最后一步拆成 1 级和 2 级，就会自然得到和斐波那契几乎一样的转移。
     * 面试关注点：初始状态写在哪、滚动变量更新顺序会不会覆盖旧值、n 很小时是否单独处理。
     * Tips：它和爬楼梯同构，先看题目有没有额外取模要求。
     */
    public int numWays(int n) {
        return 0;
    }

    public static class 最大子数组和 {
        /**
         * 53. 最大子数组和
         * 力扣链接：<a href="https://leetcode.cn/problems/maximum-subarray/">53. 最大子数组和</a>
         * 考察频率：360
         * 核心思路：这题的核心是定义“必须以当前位置结尾的最大和”。这样每一步只需要决定是接上前面的子数组，还是从当前数字重新开始。
         * 面试关注点：状态是否明确限定为“以当前位置结尾”、负数或重开一段时状态怎么更新。
         * Tips：状态只关心“必须以 i 结尾”。
         */
        public int maxSubArray(int[] nums) {
            return 0;
        }
    }

    public static class 连续子数组的最大和 {
        /**
         * 100304. 连续子数组的最大和
         * 力扣链接：<a href="https://leetcode.cn/problems/lian-xu-zi-shu-zu-de-zui-da-he-lcof/">100304. 连续子数组的最大和</a>
         * 考察频率：37
         * 核心思路：这题的核心是定义“必须以当前位置结尾的最大和”。这样每一步只需要决定是接上前面的子数组，还是从当前数字重新开始。
         * 面试关注点：状态是否明确限定为“以当前位置结尾”、负数或重开一段时状态怎么更新。
         * Tips：这题和 53 同构，LCR 版本别把状态和答案变量混了。
         */
        public int maxSubArray(int[] nums) {
            return 0;
        }
    }

    /**
     * 152. 乘积最大子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-product-subarray/">152. 乘积最大子数组</a>
     * 考察频率：80
     * 核心思路：乘积题和求和题不同，负数会让最大最小互换。所以面试里要同时维护当前位置结尾的最大乘积和最小乘积。
     * 面试关注点：状态是否明确限定为“以当前位置结尾”、负数或重开一段时状态怎么更新。
     * Tips：负数会翻转大小，最大值和最小值要一起记。
     */
    public int maxProduct(int[] nums) {
        return 0;
    }

    public static class 打家劫舍 {
        /**
         * 198. 打家劫舍
         * 力扣链接：<a href="https://leetcode.cn/problems/house-robber/">198. 打家劫舍</a>
         * 考察频率：72
         * 核心思路：打家劫舍类题的核心都是把选择拆成“偷当前”与“不偷当前”两种来源。先把状态含义说清楚，再决定是线性转移还是把环拆成两条线性子问题。
         * 面试关注点：偷当前和不偷当前两种状态怎么转、`dp[i]` 到底代表前 i 家还是第 i 家、能否自然压缩成两个变量。
         * Tips：偷当前就必须跳过前一家。
         */
        public int rob(int[] nums) {
            return 0;
        }
    }

    public static class 打家劫舍II {
        /**
         * 213. 打家劫舍 II
         * 力扣链接：<a href="https://leetcode.cn/problems/house-robber-ii/">213. 打家劫舍 II</a>
         * 考察频率：36
         * 核心思路：打家劫舍类题的核心都是把选择拆成“偷当前”与“不偷当前”两种来源。先把状态含义说清楚，再决定是线性转移还是把环拆成两条线性子问题。
         * 面试关注点：成环后为什么必须拆成“选首不选尾”和“选尾不选首”两条线性子问题、边界只有一两间房时怎么处理。
         * Tips：成环就拆成两段线性打家劫舍。
         */
        public int rob(int[] nums) {
            return 0;
        }
    }

    // 路径型 DP

    /**
     * 62. 不同路径
     * 力扣链接：<a href="https://leetcode.cn/problems/unique-paths/">62. 不同路径</a>
     * 考察频率：73
     * 核心思路：路径型 DP 最重要的是先定义 `dp[i][j]` 表示走到当前格子的方案数。无障碍时来自上和左，有障碍时则直接把当前位置置零。
     * 面试关注点：第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。
     * Tips：首行首列先铺好，后面就是上加左。
     */
    public int uniquePaths(int m, int n) {
        return 0;
    }

    /**
     * 63. 不同路径 II
     * 力扣链接：<a href="https://leetcode.cn/problems/unique-paths-ii/">63. 不同路径 II</a>
     * 考察频率：26
     * 核心思路：路径型 DP 最重要的是先定义 `dp[i][j]` 表示走到当前格子的方案数。无障碍时来自上和左，有障碍时则直接把当前位置置零。
     * 面试关注点：第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。
     * Tips：遇到障碍直接清零，别让它继续参与转移。
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return 0;
    }

    /**
     * 64. 最小路径和
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-path-sum/">64. 最小路径和</a>
     * 考察频率：93
     * 核心思路：这题和不同路径的框架很像，只是“计数”改成了“取最小代价”。每个格子都从上方和左方的最优值转移而来，再加上当前权重。
     * 面试关注点：第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。
     * Tips：网格 DP 只是把“方案数”换成“最小代价”。
     */
    public int minPathSum(int[][] grid) {
        return 0;
    }

    /**
     * 120. 三角形最小路径和
     * 力扣链接：<a href="https://leetcode.cn/problems/triangle/">120. 三角形最小路径和</a>
     * 考察频率：33
     * 核心思路：三角形 DP 的关键在于每个位置只会从上一层相邻的两个位置转移。面试里既可以自顶向下推，也可以自底向上原地收缩状态。
     * 面试关注点：第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。
     * Tips：每个点只看上一层相邻两格。
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        return 0;
    }

    /**
     * 221. 最大正方形
     * 力扣链接：<a href="https://leetcode.cn/problems/maximal-square/">221. 最大正方形</a>
     * 考察频率：85
     * 核心思路：正方形题的亮点是状态只在当前位置为 1 时才有意义。`dp[i][j]` 取上、左、左上三者最小值再加一，代表以当前点为右下角的最大边长。
     * 面试关注点：第一行第一列怎么初始化、当前位置来自哪些方向、二维 DP 能否安全压成一维。
     * Tips：右下角状态，取上左左上最小值再加一。
     */
    public int maximalSquare(char[][] matrix) {
        return 0;
    }

    // 背包与计数

    /**
     * 279. 完全平方数
     * 力扣链接：<a href="https://leetcode.cn/problems/perfect-squares/">279. 完全平方数</a>
     * 考察频率：24
     * 核心思路：这题很像完全背包。每个平方数都可以重复使用，因此要思考的是组成总和 i 的最少数量能否由更小状态转移得到。
     * 面试关注点：这是 0/1 背包还是完全背包、遍历顺序为什么这样写、计数型和最值型状态能不能混用。
     * Tips：把平方数当物品，就是完全背包。
     */
    public int numSquares(int n) {
        return 0;
    }

    /**
     * 322. 零钱兑换
     * 力扣链接：<a href="https://leetcode.cn/problems/coin-change/">322. 零钱兑换</a>
     * 考察频率：130
     * 核心思路：零钱兑换题先把状态定义清楚：一个是最少硬币数，一个是组合总数。面试里最常问的其实是遍历顺序为什么不同，以及这两题为什么不能套同一个模板。
     * 面试关注点：这是 0/1 背包还是完全背包、遍历顺序为什么这样写、计数型和最值型状态能不能混用。
     * Tips：求最少硬币数，本质是最值型完全背包。
     */
    public int coinChange(int[] coins, int amount) {
        return 0;
    }

    /**
     * 518. 零钱兑换 II
     * 力扣链接：<a href="https://leetcode.cn/problems/coin-change-ii/">518. 零钱兑换 II</a>
     * 考察频率：47
     * 核心思路：零钱兑换题先把状态定义清楚：一个是最少硬币数，一个是组合总数。面试里最常问的其实是遍历顺序为什么不同，以及这两题为什么不能套同一个模板。
     * 面试关注点：这是 0/1 背包还是完全背包、遍历顺序为什么这样写、计数型和最值型状态能不能混用。
     * Tips：求方案数时，遍历顺序不能写成排列数。
     */
    public int change(int amount, int[] coins) {
        return 0;
    }

    /**
     * 91. 解码方法
     * 力扣链接：<a href="https://leetcode.cn/problems/decode-ways/">91. 解码方法</a>
     * 考察频率：42
     * 核心思路：解码题的核心是把当前位置看成“单独解码一位”或“和前一位合起来解码两位”。但这两个分支是否可行完全取决于字符是否合法。
     * 面试关注点：前缀状态如何定义、哪些子串是非法的、枚举切分点时有没有做无效转移。
     * Tips：单字符和双字符两条路，都要先判是否合法。
     */
    public int numDecodings(String s) {
        return 0;
    }

    /**
     * 139. 单词拆分
     * 力扣链接：<a href="https://leetcode.cn/problems/word-break/">139. 单词拆分</a>
     * 考察频率：67
     * 核心思路：这题的切法是让 `dp[i]` 表示前 i 个字符能否被合法拆开。之后枚举最后一个单词的起点，只要前缀可达且后缀在字典里即可转移。
     * 面试关注点：前缀状态如何定义、哪些子串是非法的、枚举切分点时有没有做无效转移。
     * Tips：`dp[i]` 看前 i 个字符能不能拆开。
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        return false;
    }

    /**
     * 416. 分割等和子集
     * 力扣链接：<a href="https://leetcode.cn/problems/partition-equal-subset-sum/">416. 分割等和子集</a>
     * 考察频率：29
     * 核心思路：题目可以先转成 0/1 背包：看能否选出若干数恰好凑到总和的一半。这样原问题就从“分组”变成了“是否可达”。
     * 面试关注点：这是 0/1 背包还是完全背包、遍历顺序为什么这样写、计数型和最值型状态能不能混用。
     * Tips：先把题意改写成容量为 `sum / 2` 的 0/1 背包。
     */
    public boolean canPartition(int[] nums) {
        return false;
    }

    // 序列型 DP

    /**
     * 300. 最长上升子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-increasing-subsequence/">300. 最长上升子序列</a>
     * 考察频率：248
     * 核心思路：LIS 面试通常先说 O(n^2) 的经典 DP，再补上 O(n log n) 的二分优化。优化版并不是在真的构造序列，而是在维护不同长度递增子序列的最小结尾。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：先会 O(n^2) DP，再补二分优化。
     */
    public int lengthOfLIS(int[] nums) {
        return 0;
    }

    /**
     * 673. 最长递增子序列的个数
     * 力扣链接：<a href="https://leetcode.cn/problems/number-of-longest-increasing-subsequence/">673. 最长递增子序列的个数</a>
     * 考察频率：26
     * 核心思路：这题比 LIS 多维护一组“方案数”。当某个位置能接出更长序列时要覆盖长度和计数；若能接出同样长的序列，则只累加计数。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：长度和方案数要同步维护。
     */
    public int findNumberOfLIS(int[] nums) {
        return 0;
    }

    /**
     * 718. 最长重复子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-length-of-repeated-subarray/">718. 最长重复子数组</a>
     * 考察频率：66
     * 核心思路：它和最长公共子序列最大的区别是要求连续，所以状态只能从左上角继承。只要当前两个元素不同，当前位置的连续长度就必须清零。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：连续题只认左上角转移，一断就清零。
     */
    public int findLength(int[] nums1, int[] nums2) {
        return 0;
    }

    /**
     * 516. 最长回文子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-palindromic-subsequence/">516. 最长回文子序列</a>
     * 考察频率：34
     * 核心思路：回文子序列的状态设计通常围绕区间展开。若两端字符相同，就把问题缩到内部区间；否则只能舍弃一端取更优结果。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：区间 DP 常从短区间往长区间推。
     */
    public int longestPalindromeSubseq(String s) {
        return 0;
    }

    /**
     * 1250. 最长公共子序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-common-subsequence/">1250. 最长公共子序列</a>
     * 考察频率：184
     * 核心思路：LCS 是典型双序列 DP。两个字符相等时从左上角加一，不等时就在“舍弃 text1 当前字符”和“舍弃 text2 当前字符”之间取最大。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：相等看左上，不等看上和左。
     */
    public int longestCommonSubsequence(String text1, String text2) {
        return 0;
    }

    // 字符串状态设计

    /**
     * 72. 编辑距离
     * 力扣链接：<a href="https://leetcode.cn/problems/edit-distance/">72. 编辑距离</a>
     * 考察频率：191
     * 核心思路：编辑距离的关键是把最后一步拆成插入、删除、替换三种操作。只要 `dp[i][j]` 的含义足够清楚，这三个来源就很好解释。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：最后一步只可能是增、删、改。
     */
    public int minDistance(String word1, String word2) {
        return 0;
    }

    /**
     * 97. 交错字符串
     * 力扣链接：<a href="https://leetcode.cn/problems/interleaving-string/">97. 交错字符串</a>
     * 考察频率：30
     * 核心思路：这题的状态要同时跟踪 s1 和 s2 已经用了多少字符。当前位只要能由 s1 或 s2 的某一方匹配出来，就说明这个状态可达。
     * 面试关注点：状态维度为什么够用、相等和不等时分别从哪些来源转移、边界长度为 0 时如何初始化。
     * Tips：当前字符由谁提供，状态就从谁那里转来。
     */
    public boolean isInterleave(String s1, String s2, String s3) {
        return false;
    }

    /**
     * 264. 丑数 II
     * 力扣链接：<a href="https://leetcode.cn/problems/ugly-number-ii/">264. 丑数 II</a>
     * 考察频率：25
     * 核心思路：丑数序列的关键不是试除，而是有序生成。用多个指针分别指向乘 2、乘 3、乘 5 的候选位置，每次取最小值推进即可。
     * 面试关注点：状态设计是否抓住了问题本质、特殊字符或多指针状态有没有遗漏、优化后的转移还能否自圆其说。
     * Tips：三指针同步推进 2、3、5 三条候选链。
     */
    public int nthUglyNumber(int n) {
        return 0;
    }

    public static class 正则表达式匹配 {
        /**
         * 10. 正则表达式匹配
         * 力扣链接：<a href="https://leetcode.cn/problems/regular-expression-matching/">10. 正则表达式匹配</a>
         * 考察频率：37
         * 核心思路：这类匹配题难点不在遍历，而在状态含义和特殊字符规则。先把 `dp[i][j]` 定义成前缀是否匹配，再分别讨论普通字符和通配字符如何转移。
         * 面试关注点：状态设计是否抓住了问题本质、特殊字符或多指针状态有没有遗漏、优化后的转移还能否自圆其说。
         * Tips：`*` 绑定的是前一个字符，别单独理解。
         */
        public boolean isMatch(String s, String p) {
            return false;
        }
    }

    public static class 通配符匹配 {
        /**
         * 44. 通配符匹配
         * 力扣链接：<a href="https://leetcode.cn/problems/wildcard-matching/">44. 通配符匹配</a>
         * 考察频率：30
         * 核心思路：这类匹配题难点不在遍历，而在状态含义和特殊字符规则。先把 `dp[i][j]` 定义成前缀是否匹配，再分别讨论普通字符和通配字符如何转移。
         * 面试关注点：状态设计是否抓住了问题本质、特殊字符或多指针状态有没有遗漏、优化后的转移还能否自圆其说。
         * Tips：`?` 管一个字符，`*` 管空串或多字符。
         */
        public boolean isMatch(String s, String p) {
            return false;
        }
    }

    // 困难状态转换

    /**
     * 923. 鸡蛋掉落
     * 力扣链接：<a href="https://leetcode.cn/problems/super-egg-drop/">923. 鸡蛋掉落</a>
     * 考察频率：29
     * 核心思路：鸡蛋掉落直接按楼层和鸡蛋数做 DP 很难优化。更适合面试的解释是反过来定义：给定操作次数和鸡蛋数，最多能确认多少层，这样转移就会非常顺。
     * 面试关注点：状态设计是否抓住了问题本质、特殊字符或多指针状态有没有遗漏、优化后的转移还能否自圆其说。
     * Tips：反着想：m 次操作、k 个蛋最多能测多少层。
     */
    public int superEggDrop(int k, int n) {
        return 0;
    }
}
