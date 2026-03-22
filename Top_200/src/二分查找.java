/**
 * 刷题定位：标准二分模板、边界二分和答案空间二分。
 * 本章刷题顺序：标准模板 -> 边界查找 -> 二维映射 -> 旋转数组 -> 值域/分割线二分。
 */
public class 二分查找 {

    // 标准二分与边界二分

    public static class 二分查找题 {
        /**
         * 792. 二分查找
         * 力扣链接：<a href="https://leetcode.cn/problems/binary-search/">792. 二分查找</a>
         * 考察频率：141
         * 核心思路：标准二分题的重点不是答案本身，而是先把循环不变量固定住。只要明确当前区间一定包含目标可能位置，边界更新就不会写乱。
         * 面试关注点：模板边界、找不到时的返回值、循环退出条件和 mid 偏移写法。
         * Tips：先定区间语义，再写 `mid` 和收边界。
         */
        public int search(int[] nums, int target) {
            return 0;
        }
    }

    /**
     * 69. x 的平方根
     * 力扣链接：<a href="https://leetcode.cn/problems/sqrtx/">69. x 的平方根</a>
     * 考察频率：143
     * 核心思路：这题做的不是精确小数，而是找最大的 mid 使得 mid^2 <= x。只要这个单调条件定住，剩下就是标准边界二分。
     * 面试关注点：mid 平方溢出问题、左闭右闭还是左闭右开、返回的是 floor 还是精确根。
     * Tips：别忘了题目要的是整数部分，也就是 floor。
     */
    public int mySqrt(int x) {
        return 0;
    }

    /**
     * 34. 在排序数组中查找元素的第一个和最后一个位置
     * 力扣链接：<a href="https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/">34. 在排序数组中查找元素的第一个和最后一个位置</a>
     * 考察频率：99
     * 核心思路：这题本质是两次边界二分。先找左边界，再找右边界，用同一套模板分别逼近第一个大于等于 target 和第一个大于 target 的位置。
     * 面试关注点：左右边界是否分两次二分、目标不存在时的兜底、区间收缩有没有越界。
     * Tips：边界题常常不是一次二分，而是左右边界各做一次。
     */
    public int[] searchRange(int[] nums, int target) {
        return new int[0];
    }

    // 变形二分

    /**
     * 74. 搜索二维矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/search-a-2d-matrix/">74. 搜索二维矩阵</a>
     * 考察频率：45
     * 核心思路：因为矩阵按行展开后仍然整体有序，可以直接把它看成一维有序数组做二分。关键是能快速在一维下标和二维坐标之间来回映射。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：把二维坐标映射成一维下标，题目就退化成普通二分。
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        return false;
    }

    /**
     * 153. 寻找旋转排序数组中的最小值
     * 力扣链接：<a href="https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/">153. 寻找旋转排序数组中的最小值</a>
     * 考察频率：56
     * 核心思路：旋转数组题的关键在于利用至少一半区间仍然有序这个性质。通过比较 mid 和 right，就能判断最小值一定落在哪一边。
     * 面试关注点：哪一半有序的判定条件、等号边界怎么收、旋转点靠近边界时是否仍成立。
     * Tips：看 `mid` 和 `right`，最小值在哪边就很清楚了。
     */
    public int findMin(int[] nums) {
        return 0;
    }

    public static class 搜索旋转排序数组 {
        /**
         * 33. 搜索旋转排序数组
         * 力扣链接：<a href="https://leetcode.cn/problems/search-in-rotated-sorted-array/">33. 搜索旋转排序数组</a>
         * 考察频率：300
         * 核心思路：这题比普通二分多一步：先判断哪一半有序，再看 target 是否落在有序半边。只要这个区间判断清楚，就还能保持对数复杂度。
         * 面试关注点：哪一半有序的判定条件、等号边界怎么收、旋转点靠近边界时是否仍成立。
         * Tips：先判断哪一半有序，再判断 target 该不该留在这半边。
         */
        public int search(int[] nums, int target) {
            return 0;
        }
    }

    /**
     * 162. 寻找峰值
     * 力扣链接：<a href="https://leetcode.cn/problems/find-peak-element/">162. 寻找峰值</a>
     * 考察频率：78
     * 核心思路：峰值题的切法是利用相邻元素不等带来的坡度信息。比较 mid 和右侧元素后，总能确定至少有一边一定存在峰值，因此可以安全舍弃另一半。
     * 面试关注点：峰值存在性的单调性依据、mid 与右侧比较后为什么能舍弃一半区间。
     * Tips：比较坡度就够了，常用 `nums[mid]` 和 `nums[mid + 1]`。
     */
    public int findPeakElement(int[] nums) {
        return 0;
    }

    // 值域与分割线二分

    /**
     * 287. 寻找重复数
     * 力扣链接：<a href="https://leetcode.cn/problems/find-the-duplicate-number/">287. 寻找重复数</a>
     * 考察频率：35
     * 核心思路：这题虽然也能做值域二分，但面试里更亮眼的是把数组看成链表并套用快慢指针。因为值域落在索引范围内，重复值就等价于一条环的入口。
     * 面试关注点：快慢指针映射成环的理由，或值域二分时计数单调性为什么成立。
     * Tips：数组也能判环，因为值会带你跳到下一个索引。
     */
    public int findDuplicate(int[] nums) {
        return 0;
    }

    /**
     * 4. 寻找两个正序数组的中位数
     * 力扣链接：<a href="https://leetcode.cn/problems/median-of-two-sorted-arrays/">4. 寻找两个正序数组的中位数</a>
     * 考察频率：165
     * 核心思路：这题不是把两个数组真的合并，而是去找一条合法分割线。保证左半边元素个数固定，再用二分只在较短数组上移动切口，就能把难题降成边界判断题。
     * 面试关注点：二分为什么只在短数组上做、分割线左右元素比较、奇偶总长度的答案回填。
     * Tips：中位数题先找分割线，不要先想合并。
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return 0D;
    }
}
