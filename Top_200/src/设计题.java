/**
 * 刷题定位：接口设计、复杂度约束和数据结构配合。
 * 本章刷题顺序：基础栈队列设计 -> Trie/随机化 -> 数据流 -> 缓存设计。
 */
public class 设计题 {

    // 基础栈队列设计

    /**
     * 155. 最小栈
     * 力扣链接：<a href="https://leetcode.cn/problems/min-stack/">155. 最小栈</a>
     * 考察频率：98
     * 核心思路：设计最小栈的重点是让 `getMin` 也保持 O(1)。因此除了正常栈，还要同步维护一份到当前位置为止的最小值信息。
     * 面试关注点：最小值栈是同步压栈还是按需压栈、相同最小值出栈时如何保持正确性。
     * Tips：最小栈一定要额外同步维护最小值。
     */
    public static class 最小栈 {
        public 最小栈() {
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
     * 考察频率：143
     * 核心思路：这类题的本质是用两个相反方向的容器完成顺序反转。一个负责接收新元素，另一个负责按队头顺序吐出老元素。
     * 面试关注点：什么时候需要把输入栈倒到输出栈、能否每次操作都倒、摊还复杂度为何仍是 O(1)。
     * Tips：输入栈收集，输出栈吐出，别每次都倒。
     */
    public static class 用栈实现队列 {
        public 用栈实现队列() {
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
     * 考察频率：47
     * 核心思路：这类题的本质是用两个相反方向的容器完成顺序反转。一个负责接收新元素，另一个负责按队头顺序吐出老元素。
     * 面试关注点：什么时候需要把输入栈倒到输出栈、能否每次操作都倒、摊还复杂度为何仍是 O(1)。
     * Tips：输入栈收集，输出栈吐出，别每次都倒。
     */
    public static class 用两个栈实现队列 {
        public 用两个栈实现队列() {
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
     * 考察频率：35
     * 核心思路：队列模拟栈的关键是把最新元素轮转到队头。这样虽然底层仍是 FIFO，但对外就能表现出 LIFO 的行为。
     * 面试关注点：单队列轮转和双队列写法的取舍、最新元素如何被维护到队头。
     * Tips：想模拟栈，就把最新元素轮转到队头。
     */
    public static class 用队列实现栈 {
        public 用队列实现栈() {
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

    // Trie 与随机化

    /**
     * 208. 实现 Trie (前缀树)
     * 力扣链接：<a href="https://leetcode.cn/problems/implement-trie-prefix-tree/">208. 实现 Trie (前缀树)</a>
     * 考察频率：39
     * 核心思路：Trie 的核心不是搜索本身，而是把公共前缀共享成树结构。插入和查询都只是沿着字符路径往下走，是否为完整单词再额外标记。
     * 面试关注点：节点里要不要存完整单词结束标记、搜索和 startsWith 为什么只差最后一步判定。
     * Tips：Trie 就是把公共前缀共享起来。
     */
    public static class 实现Trie前缀树 {
        public 实现Trie前缀树() {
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
     * 考察频率：32
     * 核心思路：这题设计的关键是既要能恢复原数组，又要做到等概率打乱。面试里标准解法是保存原始数组副本，并用 Fisher-Yates 洗牌。
     * 面试关注点：reset 如何保证返回原始顺序、shuffle 为什么必须做到等概率、随机交换区间如何选择。
     * Tips：等概率打乱优先想 Fisher-Yates。
     */
    public static class 打乱数组 {
        public 打乱数组(int[] nums) {
        }

        public int[] reset() {
            return new int[0];
        }

        public int[] shuffle() {
            return new int[0];
        }
    }

    // 数据流与缓存

    /**
     * 295. 数据流的中位数
     * 力扣链接：<a href="https://leetcode.cn/problems/find-median-from-data-stream/">295. 数据流的中位数</a>
     * 考察频率：34
     * 核心思路：数据流中位数最经典的做法是两个堆：左边大根堆存较小一半，右边小根堆存较大一半。关键是一直维护好两边的有序关系和数量平衡。
     * 面试关注点：两个堆各自维护哪一半数据、插入后先放哪边再平衡、奇偶长度下中位数如何读取。
     * Tips：左大根、右小根，核心是两边数量平衡。
     */
    public static class 数据流的中位数 {
        public 数据流的中位数() {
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
     * 考察频率：873
     * 核心思路：LRU 的目标是同时做到 `get` / `put` O(1)。因此一定要把“按 key 直达节点”和“按最近使用顺序调整位置”这两件事拆给哈希表和双向链表分别处理。
     * 面试关注点：哈希表和双向链表各自承担什么职责、已有 key 更新时是否也要挪到头部、容量满时淘汰尾节点的顺序有没有写反。
     * Tips：哈希表管定位，双向链表管新旧顺序。
     */
    public static class LRU缓存机制 {
        public LRU缓存机制(int capacity) {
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
     * 考察频率：55
     * 核心思路：LFU 和 LRU 的不同在于淘汰依据从“最近最少使用”变成了“使用频次最少，同频再比时序”。面试里要先把两个维度如何组织说清楚。
     * 面试关注点：频次提升时节点如何从旧桶摘下并挂到新桶、同频次下如何维持最近最少使用、最小频次指针何时更新。
     * Tips：LFU 难点不在 get/put，而在“频次桶 + 同频时序”这层组织。
     */
    public static class LFU缓存 {
        public LFU缓存(int capacity) {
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
     * 考察频率：90
     * 核心思路：这题不是硬凑公式，而是把 Rand7 组合成更大的等概率样本空间，再用拒绝采样丢掉多余区间。关键是保持每个结果等概率。
     * 面试关注点：拒绝采样为什么不会破坏均匀性、丢弃区间怎么选、期望调用次数是否能解释。
     * Tips：Rand10 的关键不是公式，是拒绝采样。
     */
    public static class 用Rand7实现Rand10 {
        public int rand10() {
            return 0;
        }
    }
}
