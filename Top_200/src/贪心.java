public class 贪心 {


    /**
     * 55. 跳跃游戏
     * 力扣链接：<a href="https://leetcode.cn/problems/jump-game/">55. 跳跃游戏</a>
     * 题型标签：贪心、数组
     * 核心思路：贪心题的关键不是“顺手这么做”，而是证明当前局部决策不会破坏后续最优。面试里把这个不可回退的理由讲出来，答案才算真正立住。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public boolean canJump(int[] nums) {
        return false;
    }


    /**
     * 45. 跳跃游戏 II
     * 力扣链接：<a href="https://leetcode.cn/problems/jump-game-ii/">45. 跳跃游戏 II</a>
     * 题型标签：贪心、数组
     * 核心思路：贪心题的关键不是“顺手这么做”，而是证明当前局部决策不会破坏后续最优。面试里把这个不可回退的理由讲出来，答案才算真正立住。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public int jump(int[] nums) {
        return 0;
    }


    /**
     * 135. 分发糖果
     * 力扣链接：<a href="https://leetcode.cn/problems/candy/">135. 分发糖果</a>
     * 题型标签：贪心、数组
     * 核心思路：贪心题的关键不是“顺手这么做”，而是证明当前局部决策不会破坏后续最优。面试里把这个不可回退的理由讲出来，答案才算真正立住。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public int candy(int[] ratings) {
        return 0;
    }


    /**
     * 134. 加油站
     * 力扣链接：<a href="https://leetcode.cn/problems/gas-station/">134. 加油站</a>
     * 题型标签：贪心、数组
     * 核心思路：加油站题先看总油量是否足够覆盖总消耗，不够就直接无解。若总量可行，当某一段累计油量变负时，说明这段中的任何点都不可能是起点。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public int canCompleteCircuit(int[] gas, int[] cost) {
        return 0;
    }


    /**
     * 670. 最大交换
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-swap/">670. 最大交换</a>
     * 题型标签：贪心、数组
     * 核心思路：贪心题的关键不是“顺手这么做”，而是证明当前局部决策不会破坏后续最优。面试里把这个不可回退的理由讲出来，答案才算真正立住。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public int maximumSwap(int num) {
        return 0;
    }


    /**
     * 179. 最大数
     * 力扣链接：<a href="https://leetcode.cn/problems/largest-number/">179. 最大数</a>
     * 题型标签：贪心、数组
     * 核心思路：最大数的关键不在普通升降序，而在自定义比较规则：比较 a+b 和 b+a 哪个更大。只要能把这个比较器的含义解释清楚，后面的排序就只是实现细节。
     * 面试关注点：局部最优为何能推出全局最优、反例是否存在、边界段如何处理。
     * Tips：能不能不回头，是贪心成立的核心。
     */
    public String largestNumber(int[] nums) {
        return null;
    }
}
