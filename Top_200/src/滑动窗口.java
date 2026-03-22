/**
 * 刷题定位：面试里最常考的不定长窗口与单调队列窗口。
 * 本章刷题顺序：基础窗口模板 -> 计数约束窗口 -> 覆盖型窗口 -> 单调队列窗口 -> 复杂变体。
 */
public class 滑动窗口 {

    // 基础窗口模板

    /**
     * 3. 无重复字符的最长子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-substring-without-repeating-characters/">3. 无重复字符的最长子串</a>
     * 考察频率：1079
     * 核心思路：这题是滑动窗口母题。右指针负责扩张窗口，左指针负责在出现重复字符时收缩，整个过程始终维护“窗口内无重复”这个不变量。
     * 面试关注点：窗口里字符计数还是最近位置、左边界何时跳、重复字符出现后怎么保证窗口仍合法。
     * Tips：窗口里一旦重复，就移动左边界直到恢复唯一。
     */
    public int lengthOfLongestSubstring(String s) {
        return 0;
    }

    /**
     * 209. 长度最小的子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-size-subarray-sum/">209. 长度最小的子数组</a>
     * 考察频率：70
     * 核心思路：因为数组元素为正，窗口和随着右扩只会增大，所以一旦达到 target 就可以立即收缩左边界。面试里核心是解释为什么这种收缩不会漏掉更短答案。
     * 面试关注点：长度最小的子数组 这题面试里常追问窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性，以及为什么当前写法能稳定达到题目要求的复杂度。
     * Tips：正数数组里，满足条件后就立刻缩左边。
     */
    public int minSubArrayLen(int target, int[] nums) {
        return 0;
    }

    /**
     * 1046. 最大连续1的个数 III
     * 力扣链接：<a href="https://leetcode.cn/problems/max-consecutive-ones-iii/">1046. 最大连续1的个数 III</a>
     * 考察频率：27
     * 核心思路：把题目转成“窗口里最多允许出现 k 个 0”。只要 0 的数量超预算就缩左边界，窗口长度的最大值就是答案。
     * 面试关注点：允许翻转的 0 数量如何维护、窗口何时必须收缩、k 为 0 的退化场景。
     * Tips：把 0 的数量当预算。
     */
    public int longestOnes(int[] nums, int k) {
        return 0;
    }

    // 进阶窗口题

    /**
     * 76. 最小覆盖子串
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-window-substring/">76. 最小覆盖子串</a>
     * 考察频率：123
     * 核心思路：最小覆盖子串不是暴力枚举所有区间，而是维护一个始终可解释的窗口。先扩张直到满足覆盖要求，再尽量收缩左边界，过程中持续更新最优答案。
     * 面试关注点：窗口满足条件的判定标准、左边界收缩顺序、最优答案何时更新才不会漏。
     * Tips：先扩到满足，再缩到最短。
     */
    public String minWindow(String s, String t) {
        return null;
    }

    /**
     * 239. 滑动窗口最大值
     * 力扣链接：<a href="https://leetcode.cn/problems/sliding-window-maximum/">239. 滑动窗口最大值</a>
     * 考察频率：142
     * 核心思路：滑动窗口最大值不需要每次重扫窗口，而是维护一个单调递减队列。队首始终是当前窗口最大值候选，窗口右移时把过期元素及时踢掉即可。
     * 面试关注点：队列里存值还是存下标、过期元素删除时机、重复值如何共存。
     * Tips：队首永远是当前窗口答案。
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        return new int[0];
    }

    /**
     * 395. 至少有K个重复字符的最长子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-substring-with-at-least-k-repeating-characters/">395. 至少有K个重复字符的最长子串</a>
     * 考察频率：26
     * 核心思路：这题常见切法是滑窗或分治，关键是找到让当前区间失效的“坏字符”。只要某个字符出现次数小于 k，它就不可能出现在任何合法答案的中间。
     * 面试关注点：至少有K个重复字符的最长子串 这题面试里常追问窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性，以及为什么当前写法能稳定达到题目要求的复杂度。
     * Tips：出现次数小于 k 的坏字符，往往就是分治切口。
     */
    public int longestSubstring(String s, int k) {
        return 0;
    }
}
