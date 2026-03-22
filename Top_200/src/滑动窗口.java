public class 滑动窗口 {


    /**
     * 3. 无重复字符的最长子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-substring-without-repeating-characters/">3. 无重复字符的最长子串</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：这类题先明确窗口里到底维护什么状态，再决定右边何时扩、左边何时缩。面试里关键是解释清楚窗口为什么合法，以及收缩后为什么不会漏掉答案。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public int lengthOfLongestSubstring(String s) {
        return 0;
    }


    /**
     * 76. 最小覆盖子串
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-window-substring/">76. 最小覆盖子串</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：最小覆盖子串不是暴力枚举所有区间，而是维护一个始终可解释的窗口。先扩张直到满足覆盖要求，再尽量收缩左边界，过程中持续更新最优答案。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public String minWindow(String s, String t) {
        return null;
    }


    /**
     * 209. 长度最小的子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/minimum-size-subarray-sum/">209. 长度最小的子数组</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：这类题先明确窗口里到底维护什么状态，再决定右边何时扩、左边何时缩。面试里关键是解释清楚窗口为什么合法，以及收缩后为什么不会漏掉答案。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public int minSubArrayLen(int target, int[] nums) {
        return 0;
    }


    /**
     * 239. 滑动窗口最大值
     * 力扣链接：<a href="https://leetcode.cn/problems/sliding-window-maximum/">239. 滑动窗口最大值</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：滑动窗口最大值不需要每次重扫窗口，而是维护一个单调递减队列。队首始终是当前窗口最大值候选，窗口右移时把过期元素及时踢掉即可。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        return new int[0];
    }


    /**
     * 395. 至少有K个重复字符的最长子串
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-substring-with-at-least-k-repeating-characters/">395. 至少有K个重复字符的最长子串</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：这题常见切法是滑窗或分治，关键是找到让当前区间失效的“坏字符”。只要某个字符出现次数小于 k，它就不可能出现在任何合法答案的中间。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public int longestSubstring(String s, int k) {
        return 0;
    }


    /**
     * 1046. 最大连续1的个数 III
     * 力扣链接：<a href="https://leetcode.cn/problems/max-consecutive-ones-iii/">1046. 最大连续1的个数 III</a>
     * 题型标签：滑动窗口、双指针
     * 核心思路：这类题先明确窗口里到底维护什么状态，再决定右边何时扩、左边何时缩。面试里关键是解释清楚窗口为什么合法，以及收缩后为什么不会漏掉答案。
     * 面试关注点：窗口状态定义是否完整、左右边界更新顺序、复杂度是否真正做到线性。
     * Tips：先扩到合法，再缩到极致。
     */
    public int longestOnes(int[] nums, int k) {
        return 0;
    }
}
