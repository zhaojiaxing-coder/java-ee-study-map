/**
 * 刷题定位：TopK、动态最值与堆结构应用。
 * 本章刷题顺序：单堆 TopK -> 双向筛选 -> 区间调度 -> 手写堆。
 */
public class 堆 {

    // TopK 模板

    /**
     * 215. 数组中的第K个最大元素
     * 力扣链接：<a href="https://leetcode.cn/problems/kth-largest-element-in-an-array/">215. 数组中的第K个最大元素</a>
     * 考察频率：572
     * 核心思路：TopK 题的标准切法是维护一个大小为 k 的最小堆。堆顶始终代表当前前 k 大里最小的那个，因此新数字只在更大时才有资格进入堆。
     * 面试关注点：为什么维护大小为 k 的最小堆就够、堆顶和最终答案的关系、快选和堆解法如何权衡。
     * Tips：TopK 题先想大小为 k 的堆。
     */
    public int findKthLargest(int[] nums, int k) {
        return 0;
    }

    /**
     * 100301. 最小的k个数
     * 力扣链接：<a href="https://leetcode.cn/problems/zui-xiao-de-kge-shu-lcof/">100301. 最小的k个数</a>
     * 考察频率：40
     * 核心思路：和第 K 大元素类似，这题的关键也是只维护真正需要的 k 个数。面试里通常会讲最大堆保留当前最小的 k 个值。
     * 面试关注点：为什么更适合用大小为 k 的最大堆、堆满后何时替换堆顶。
     * Tips：保留最小的 k 个数，通常维护一个大小为 k 的大根堆。
     */
    public int[] inventoryManagement(int[] stock, int cnt) {
        return new int[0];
    }

    /**
     * 347. 前 K 个高频元素
     * 力扣链接：<a href="https://leetcode.cn/problems/top-k-frequent-elements/">347. 前 K 个高频元素</a>
     * 考察频率：38
     * 核心思路：这题要先把“统计频次”和“筛出前 k 个”拆开。通常先用哈希表数频次，再用大小为 k 的最小堆按频次筛选最终答案。
     * 面试关注点：统计频次和筛 TopK 的职责是否分离、堆里到底存数字还是频次对、桶排序是否更优。
     * Tips：先数频次，再筛 TopK。
     */
    public int[] topKFrequent(int[] nums, int k) {
        return new int[0];
    }

    // 调度与手写堆

    /**
     * 253. 会议室 II
     * 力扣链接：<a href="https://leetcode.cn/problems/meeting-rooms-ii/">253. 会议室 II</a>
     * 考察频率：26
     * 核心思路：这题的关键不是暴力比较区间重叠，而是把会议按开始时间排序，再用小根堆维护当前占用会议室里最早结束的那场会议。
     * 面试关注点：排序依据为什么必须是开始时间、堆顶结束时间何时可以复用会议室、最小会议室数与堆大小的关系。
     * Tips：会议室题先按开始时间排，再盯最早结束时间。
     */
    public int minMeetingRooms(int[][] intervals) {
        return 0;
    }

    /**
     * 99990006. 手撕堆排序
     * 力扣链接：无
     * 考察频率：60
     * 核心思路：手撕排序题的关键不是背代码，而是能把核心过程讲出来。你要能解释为什么分区或调整堆是正确的，以及每一步如何缩小问题规模。
     * 面试关注点：手撕堆排序 常追问堆顶代表什么、为什么只维护部分元素就够了，以及入堆出堆顺序如何保证复杂度。
     * Tips：先建堆，再把堆顶交换到尾部并持续缩堆。
     */
    public void heapSort(int[] nums) {
    }
}
