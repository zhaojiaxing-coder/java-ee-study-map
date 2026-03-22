import java.util.*;

public class 数组与双指针 {


    /**
     * 15. 三数之和
     * 力扣链接：<a href="https://leetcode.cn/problems/3sum/">15. 三数之和</a>
     * 题型标签：数组、排序、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public List<List<Integer>> threeSum(int[] nums) {
        return null;
    }


    /**
     * 88. 合并两个有序数组
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-sorted-array/">88. 合并两个有序数组</a>
     * 题型标签：数组、双指针、原地修改
     * 核心思路：如果从前往后合并，就会覆盖 nums1 里还没用到的值。更稳的写法是从尾部开始回填，把最大的数先放到最终位置。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
    }


    /**
     * 42. 接雨水
     * 力扣链接：<a href="https://leetcode.cn/problems/trapping-rain-water/">42. 接雨水</a>
     * 题型标签：数组、双指针
     * 核心思路：接雨水本质是在每个位置找左右挡板。双指针写法的解释重点是：较短一侧的上界已经确定，所以当前这一格的水量可以立刻结算。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int trap(int[] height) {
        return 0;
    }


    /**
     * 31. 下一个排列
     * 力扣链接：<a href="https://leetcode.cn/problems/next-permutation/">31. 下一个排列</a>
     * 题型标签：数组、贪心、排列
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public void nextPermutation(int[] nums) {
    }


    /**
     * 41. 缺失的第一个正数
     * 力扣链接：<a href="https://leetcode.cn/problems/first-missing-positive/">41. 缺失的第一个正数</a>
     * 题型标签：数组、双指针
     * 核心思路：这题的关键不是排序，而是把值放回它应该在的位置。只要数字落在 [1, n] 范围内，就尝试把它交换到下标 value - 1 上，最后第一个位置不对的地方就是答案。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int firstMissingPositive(int[] nums) {
        return 0;
    }


    /**
     * 11. 盛最多水的容器
     * 力扣链接：<a href="https://leetcode.cn/problems/container-with-most-water/">11. 盛最多水的容器</a>
     * 题型标签：数组、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int maxArea(int[] height) {
        return 0;
    }


    /**
     * 16. 最接近的三数之和
     * 力扣链接：<a href="https://leetcode.cn/problems/3sum-closest/">16. 最接近的三数之和</a>
     * 题型标签：数组、排序、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int threeSumClosest(int[] nums, int target) {
        return 0;
    }


    /**
     * 26. 删除排序数组中的重复项
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-duplicates-from-sorted-array/">26. 删除排序数组中的重复项</a>
     * 题型标签：数组、快慢指针、原地修改
     * 核心思路：排序数组去重最适合用快慢指针。慢指针维护去重后数组的结尾，快指针负责扫描新值，一旦遇到不同元素就写到慢指针下一个位置。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int removeDuplicates(int[] nums) {
        return 0;
    }


    /**
     * 75. 颜色分类
     * 力扣链接：<a href="https://leetcode.cn/problems/sort-colors/">75. 颜色分类</a>
     * 题型标签：数组、双指针、原地交换
     * 核心思路：这题最适合讲荷兰国旗问题。用三个区域分别维护 0、1、2 的边界，单次扫描里通过交换把当前元素放回正确区域。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public void sortColors(int[] nums) {
    }


    /**
     * 283. 移动零
     * 力扣链接：<a href="https://leetcode.cn/problems/move-zeroes/">283. 移动零</a>
     * 题型标签：数组、快慢指针、原地操作
     * 核心思路：移动零的重点是既保持非零元素相对顺序，又尽量原地完成。快指针找非零数，慢指针负责把它们压到前面，最后补零即可。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public void moveZeroes(int[] nums) {
    }


    /**
     * 189. 轮转数组
     * 力扣链接：<a href="https://leetcode.cn/problems/rotate-array/">189. 轮转数组</a>
     * 题型标签：数组、翻转、原地修改
     * 核心思路：轮转数组最常见的面试解法是三次翻转。先整体翻转，再分别翻转前 k 段和后半段，就能在 O(1) 额外空间内完成。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public void rotate(int[] nums, int k) {
    }


    /**
     * 611. 有效三角形的个数
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-triangle-number/">611. 有效三角形的个数</a>
     * 题型标签：数组、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int triangleNumber(int[] nums) {
        return 0;
    }


    /**
     * 100291. 调整数组顺序使奇数位于偶数前面
     * 力扣链接：<a href="https://leetcode.cn/problems/diao-zheng-shu-zu-shun-xu-shi-qi-shu-wei-yu-ou-shu-qian-mian-lcof/">100291. 调整数组顺序使奇数位于偶数前面</a>
     * 题型标签：数组、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public int[] exchange(int[] nums) {
        return new int[0];
    }


    /**
     * 125. 验证回文串
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-palindrome/">125. 验证回文串</a>
     * 题型标签：字符串、双指针
     * 核心思路：先把数组整理成更适合移动指针的形态，常见做法是排序、原地换位或维护前后边界。然后利用左右指针、快慢指针或固定一位再夹逼，把暴力枚举压到线性或平方复杂度。
     * 面试关注点：排序是否必要、去重顺序、原地修改时的越界和重复交换。
     * Tips：先想排序或定位，再想指针怎么缩空间。
     */
    public boolean isPalindrome(String s) {
        return false;
    }
}
