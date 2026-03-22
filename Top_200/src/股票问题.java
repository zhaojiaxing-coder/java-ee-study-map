/**
 * 刷题定位：股票状态机动态规划的典型递进。
 * 本章刷题顺序：一次交易 -> 无限次交易 -> 限次交易。
 */
public class 股票问题 {

    // 状态机基础递进

    public static class 买卖股票的最佳时机 {
        /**
         * 121. 买卖股票的最佳时机
         * 力扣链接：<a href="https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/">121. 买卖股票的最佳时机</a>
         * 考察频率：271
         * 核心思路：一次交易版本最适合先讲贪心式状态维护：一路记录历史最低买入价，并用当前价格去更新最大利润。这样其实就是最简化的状态机。
         * 面试关注点：最小买入价更新和利润更新的先后顺序、是否真只允许一次交易。
         * Tips：一次交易就盯住历史最低价。
         */
        public int maxProfit(int[] prices) {
            return 0;
        }
    }

    public static class 买卖股票的最佳时机II {
        /**
         * 122. 买卖股票的最佳时机 II
         * 力扣链接：<a href="https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/">122. 买卖股票的最佳时机 II</a>
         * 考察频率：85
         * 核心思路：无限次交易版的核心是把所有上升段利润都吃掉。无论写成状态机还是贪心，实质都是把每次可获利的涨幅累加起来。
         * 面试关注点：状态机和贪心两种解释是否都能自洽、连续上涨区间为什么可以直接累加。
         * Tips：能赚钱的上涨段都吃掉。
         */
        public int maxProfit(int[] prices) {
            return 0;
        }
    }

    public static class 买卖股票的最佳时机III {
        /**
         * 123. 买卖股票的最佳时机 III
         * 力扣链接：<a href="https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/">123. 买卖股票的最佳时机 III</a>
         * 考察频率：50
         * 核心思路：限制两次交易后，必须把状态拆成更细的“第几次持有 / 不持有”。面试里重点是说明为什么这些状态刚好覆盖了所有合法交易过程。
         * 面试关注点：四个状态怎么定义、初始化极小值为什么必要、两次交易之间的先后关系有没有写乱。
         * Tips：两次交易就把状态拆成四格。
         */
        public int maxProfit(int[] prices) {
            return 0;
        }
    }
}
