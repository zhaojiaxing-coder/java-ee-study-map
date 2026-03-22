/**
 * 刷题定位：标准二分模板、边界二分和答案空间二分。
 * 本章刷题顺序：标准模板 -> 边界查找 -> 二维映射 -> 旋转数组 -> 值域/分割线二分。
 */
public class 二分查找 {

    public static class 题792_二分查找 {
        /**
         * 792. 二分查找
         * 力扣链接：<a href="https://leetcode.cn/problems/binary-search/">792. 二分查找</a>
         * 核心思路：二分查找 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
         * 面试关注点：模板边界、找不到时的返回值、循环退出条件和 mid 偏移写法。
         * Tips：二分查找 的记忆点：先定不变量，再写循环。
         */
        public int search(int[] nums, int target) {
            return 0;
        }
    }

    /**
     * 69. x 的平方根
     * 力扣链接：<a href="https://leetcode.cn/problems/sqrtx/">69. x 的平方根</a>
     * 核心思路：x 的平方根 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
     * 面试关注点：mid 平方溢出问题、左闭右闭还是左闭右开、返回的是 floor 还是精确根。
     * Tips：x 的平方根 的记忆点：先定不变量，再写循环。
     */
    public int mySqrt(int x) {
        return 0;
    }

    /**
     * 34. 在排序数组中查找元素的第一个和最后一个位置
     * 力扣链接：<a href="https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/">34. 在排序数组中查找元素的第一个和最后一个位置</a>
     * 核心思路：在排序数组中查找元素的第一个和最后一个位置 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
     * 面试关注点：左右边界是否分两次二分、目标不存在时的兜底、区间收缩有没有越界。
     * Tips：在排序数组中查找元素的第一个和最后一个位置 的记忆点：先定不变量，再写循环。
     */
    public int[] searchRange(int[] nums, int target) {
        return new int[0];
    }

    /**
     * 74. 搜索二维矩阵
     * 力扣链接：<a href="https://leetcode.cn/problems/search-a-2d-matrix/">74. 搜索二维矩阵</a>
     * 核心思路：搜索二维矩阵 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
     * 面试关注点：起点为何这样选、行列单调性如何利用、越界退出条件是否明确。
     * Tips：搜索二维矩阵 的记忆点：先定不变量，再写循环。
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        return false;
    }

    /**
     * 153. 寻找旋转排序数组中的最小值
     * 力扣链接：<a href="https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/">153. 寻找旋转排序数组中的最小值</a>
     * 核心思路：寻找旋转排序数组中的最小值 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
     * 面试关注点：哪一半有序的判定条件、等号边界怎么收、旋转点靠近边界时是否仍成立。
     * Tips：寻找旋转排序数组中的最小值 的记忆点：先定不变量，再写循环。
     */
    public int findMin(int[] nums) {
        return 0;
    }

    public static class 题33_搜索旋转排序数组 {
        /**
         * 33. 搜索旋转排序数组
         * 力扣链接：<a href="https://leetcode.cn/problems/search-in-rotated-sorted-array/">33. 搜索旋转排序数组</a>
         * 核心思路：搜索旋转排序数组 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
         * 面试关注点：哪一半有序的判定条件、等号边界怎么收、旋转点靠近边界时是否仍成立。
         * Tips：搜索旋转排序数组 的记忆点：先定不变量，再写循环。
         */
        public int search(int[] nums, int target) {
            return 0;
        }
    }

    /**
     * 162. 寻找峰值
     * 力扣链接：<a href="https://leetcode.cn/problems/find-peak-element/">162. 寻找峰值</a>
     * 核心思路：寻找峰值 这题可以从“二分查找”里的常见套路切入。先确认答案空间有没有单调性，再决定二分的是下标、值域还是某条分割线。写代码前先把左右边界和循环不变量说清楚，后面就不容易写崩。
     * 面试关注点：峰值存在性的单调性依据、mid 与右侧比较后为什么能舍弃一半区间。
     * Tips：寻找峰值 的记忆点：先定不变量，再写循环。
     */
    public int findPeakElement(int[] nums) {
        return 0;
    }

    /**
     * 287. 寻找重复数
     * 力扣链接：<a href="https://leetcode.cn/problems/find-the-duplicate-number/">287. 寻找重复数</a>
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
     * 核心思路：这题不是把两个数组真的合并，而是去找一条合法分割线。保证左半边元素个数固定，再用二分只在较短数组上移动切口，就能把难题降成边界判断题。
     * 面试关注点：二分为什么只在短数组上做、分割线左右元素比较、奇偶总长度的答案回填。
     * Tips：中位数题先找分割线，不要先想合并。
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return 0D;
    }
}
