/**
 * 刷题定位：接口设计、复杂度约束和数据结构配合。
 * 本章刷题顺序：基础栈队列设计 -> Trie/随机化 -> 数据流 -> 缓存设计。
 */
public class 设计题 {

    /**
     * 155. 最小栈
     * 力扣链接：<a href="https://leetcode.cn/problems/min-stack/">155. 最小栈</a>
     * 核心思路：最小栈 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：最小栈 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：最小栈 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题155_最小栈 {
        public 题155_最小栈() {
        }

        public void push(int val) {
        }

        public void pop() {
        }

        public int top() {
            return 0;
        }

        public int getMin() {
            return 0;
        }
    }

    /**
     * 232. 用栈实现队列
     * 力扣链接：<a href="https://leetcode.cn/problems/implement-queue-using-stacks/">232. 用栈实现队列</a>
     * 核心思路：用栈实现队列 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：用栈实现队列 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：用栈实现队列 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题232_用栈实现队列 {
        public 题232_用栈实现队列() {
        }

        public void push(int x) {
        }

        public int pop() {
            return 0;
        }

        public int peek() {
            return 0;
        }

        public boolean empty() {
            return false;
        }
    }

    /**
     * 100273. 用两个栈实现队列
     * 力扣链接：<a href="https://leetcode.cn/problems/yong-liang-ge-zhan-shi-xian-dui-lie-lcof/">100273. 用两个栈实现队列</a>
     * 核心思路：用两个栈实现队列 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：用两个栈实现队列 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：用两个栈实现队列 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题100273_用两个栈实现队列 {
        public 题100273_用两个栈实现队列() {
        }

        public void appendTail(int value) {
        }

        public int deleteHead() {
            return 0;
        }
    }

    /**
     * 225. 用队列实现栈
     * 力扣链接：<a href="https://leetcode.cn/problems/implement-stack-using-queues/">225. 用队列实现栈</a>
     * 核心思路：用队列实现栈 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：用队列实现栈 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：用队列实现栈 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题225_用队列实现栈 {
        public 题225_用队列实现栈() {
        }

        public void push(int x) {
        }

        public int pop() {
            return 0;
        }

        public int top() {
            return 0;
        }

        public boolean empty() {
            return false;
        }
    }

    /**
     * 208. 实现 Trie (前缀树)
     * 力扣链接：<a href="https://leetcode.cn/problems/implement-trie-prefix-tree/">208. 实现 Trie (前缀树)</a>
     * 核心思路：实现 Trie (前缀树) 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：实现 Trie (前缀树) 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：实现 Trie (前缀树) 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题208_实现Trie前缀树 {
        public 题208_实现Trie前缀树() {
        }

        public void insert(String word) {
        }

        public boolean search(String word) {
            return false;
        }

        public boolean startsWith(String prefix) {
            return false;
        }
    }

    /**
     * 384. 打乱数组
     * 力扣链接：<a href="https://leetcode.cn/problems/shuffle-an-array/">384. 打乱数组</a>
     * 核心思路：打乱数组 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：打乱数组 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：打乱数组 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题384_打乱数组 {
        public 题384_打乱数组(int[] nums) {
        }

        public int[] reset() {
            return new int[0];
        }

        public int[] shuffle() {
            return new int[0];
        }
    }

    /**
     * 295. 数据流的中位数
     * 力扣链接：<a href="https://leetcode.cn/problems/find-median-from-data-stream/">295. 数据流的中位数</a>
     * 核心思路：数据流中位数最经典的做法是两个堆：左边大根堆存较小一半，右边小根堆存较大一半。关键是一直维护好两边的有序关系和数量平衡。
     * 面试关注点：数据流的中位数 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：数据流的中位数 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题295_数据流的中位数 {
        public 题295_数据流的中位数() {
        }

        public void addNum(int num) {
        }

        public double findMedian() {
            return 0D;
        }
    }

    /**
     * 146. LRU缓存机制
     * 力扣链接：<a href="https://leetcode.cn/problems/lru-cache/">146. LRU缓存机制</a>
     * 核心思路：LRU缓存机制 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：LRU缓存机制 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：LRU缓存机制 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题146_LRU缓存机制 {
        public 题146_LRU缓存机制(int capacity) {
        }

        public int get(int key) {
            return 0;
        }

        public void put(int key, int value) {
        }
    }

    /**
     * 460. LFU缓存
     * 力扣链接：<a href="https://leetcode.cn/problems/lfu-cache/">460. LFU缓存</a>
     * 核心思路：LFU 和 LRU 的不同在于淘汰依据从“最近最少使用”变成了“使用频次最少，同频再比时序”。面试里要先把两个维度如何组织说清楚。
     * 面试关注点：LFU缓存 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：LFU缓存 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题460_LFU缓存 {
        public 题460_LFU缓存(int capacity) {
        }

        public int get(int key) {
            return 0;
        }

        public void put(int key, int value) {
        }
    }

    /**
     * 903. 用 Rand7() 实现 Rand10()
     * 力扣链接：<a href="https://leetcode.cn/problems/implement-rand10-using-rand7/">903. 用 Rand7() 实现 Rand10()</a>
     * 核心思路：用 Rand7() 实现 Rand10() 这题可以从“设计题”里的常见套路切入。设计题先把对外接口和复杂度要求说清楚，再反推底层数据结构该怎么选。面试官更关心的是接口之间如何配合，以及每个操作为什么能达标。
     * 面试关注点：用 Rand7() 实现 Rand10() 这题面试官通常先问接口复杂度，再追问底层结构如何配合，以及异常边界时默认返回什么。
     * Tips：用 Rand7() 实现 Rand10() 先把接口复杂度说清楚，再反推结构。
     */
    public static class 题903_用Rand7实现Rand10 {
        public int rand10() {
            return 0;
        }
    }
}
