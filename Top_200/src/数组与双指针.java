import java.util.List;

/**
 * 刷题定位：数组原地操作、相向双指针与排序后夹逼的高频模板。
 * 本章刷题顺序：双指针入门 -> 原地数组操作 -> 相向夹逼 -> 排序后双指针 -> 综合难题。
 */
public class 数组与双指针 {

    // 基础双指针与原地操作

    /**
     * 125. 验证回文串
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-palindrome/">125. 验证回文串</a>
     * 考察频率：42
     * 核心思路：这题就是标准的相向双指针。左右指针跳过非字母数字字符后再比较，始终只关心真正参与判断的有效字符。
     * 面试关注点：字母数字过滤规则、大小写统一、双指针在遇到无效字符时怎么跳过。
     * Tips：先过滤无关字符，再首尾对撞。
     */
    public boolean isPalindrome(String s) {
        // 边界条件：空字符串/全无效字符都是回文串
        if (s == null || s.length() == 0) {
            return true;
        }

        int n = s.length();
        int left = 0;
        int right = n - 1;
        while (right > left) {
            // 左指针跳过非字母数字字符
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // 右指针跳过非字母数字字符
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // 此时left/right指向有效字符，或left >= right（循环终止）
            if (left < right) {
                // 统一转小写后比较
                char leftChar = Character.toLowerCase(s.charAt(left));
                char rightChar = Character.toLowerCase(s.charAt(right));
                if (leftChar != rightChar) {
                    return false; // 有一对不相等，直接返回false
                }
                // 指针继续移动
                left++;
                right--;
            }
        }

        return true;
    }

    /**
     * 88. 合并两个有序数组
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-sorted-array/">88. 合并两个有序数组</a>
     * 考察频率：283
     * 核心思路：如果从前往后合并，就会覆盖 nums1 里还没用到的值。更稳的写法是从尾部开始回填，把最大的数先放到最终位置。
     * 面试关注点：为什么必须从尾部回填、m 或 n 为 0 的边界、原地写回时是否会覆盖有效数据。
     * Tips：倒着填，永远不会覆盖未处理值。
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int index1 = m - 1;
        int index2 = n - 1;
        int index = m + n - 1;
        while (index1 >= 0 && index2 >= 0) {
            if (nums1[index1] > nums2[index2]) {
                nums1[index--] = nums1[index1--];
            } else {
                nums1[index--] = nums2[index2--];
            }
        }
        while (index2 >= 0) {
            nums1[index--] = nums2[index2--];
        }
    }


    /**
     * 26. 删除排序数组中的重复项
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-duplicates-from-sorted-array/">26. 删除排序数组中的重复项</a>
     * 考察频率：46
     * 核心思路：排序数组去重最适合用快慢指针。慢指针维护去重后数组的结尾，快指针负责扫描新值，一旦遇到不同元素就写到慢指针下一个位置。
     * 面试关注点：快慢指针各自语义、去重后长度的返回值、原数组前缀是否仍然有序。
     * Tips：慢指针写答案，快指针找新值。
     */
    public int removeDuplicates(int[] nums) {
        int slow = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[slow] = nums[i];
                slow++;
            }
        }
        return slow;
    }

    /**
     * 283. 移动零
     * 力扣链接：<a href="https://leetcode.cn/problems/move-zeroes/">283. 移动零</a>
     * 考察频率：66
     * 核心思路：移动零的重点是既保持非零元素相对顺序，又尽量原地完成。快指针找非零数，慢指针负责把它们压到前面，最后补零即可。
     * 面试关注点：非零元素相对顺序能否保持、是否真正原地、补零阶段是否会重复覆盖。
     * Tips：把非零稳定压前面，后面统一补零。
     */
    public void moveZeroes(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }
        }
    }

    /**
     * 100291. 调整数组顺序使奇数位于偶数前面
     * 力扣链接：<a href="https://leetcode.cn/problems/diao-zheng-shu-zu-shun-xu-shi-qi-shu-wei-yu-ou-shu-qian-mian-lcof/">100291. 调整数组顺序使奇数位于偶数前面</a>
     * 考察频率：30
     * 核心思路：这题适合用首尾双指针做原地划分。左边找偶数、右边找奇数，找到后交换，就能把奇数逐步换到前面去。
     * 面试关注点：奇偶判定条件怎么写最稳、左右指针各自何时停下、交换后是否需要继续移动，以及题目是否要求稳定顺序。
     * Tips：奇偶划分类题，先写“左找偶、右找奇、然后交换”。
     */
    public int[] trainingPlan(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (right > left) {
            while (right > left && nums[left] % 2 == 1) {
                left++;
            }
            while (right > left && nums[right] % 2 == 0) {
                right--;
            }
            swapLR(nums, left, right);
        }
        return nums;
    }

    private void swapLR(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }

    /**
     * 75. 颜色分类
     * 力扣链接：<a href="https://leetcode.cn/problems/sort-colors/">75. 颜色分类</a>
     * 考察频率：45
     * 核心思路：这题最适合讲荷兰国旗问题。用三个区域分别维护 0、1、2 的边界，单次扫描里通过交换把当前元素放回正确区域。
     * 面试关注点：三个区间边界各表示什么、交换后当前下标是否需要重看、单次扫描是否严格成立。
     * Tips：荷兰国旗三分区。
     */
    public void sortColors(int[] nums) {
//       todo : 放弃
    }

    // 相向夹逼与排序枚举

    /**
     * 11. 盛最多水的容器
     * 力扣链接：<a href="https://leetcode.cn/problems/container-with-most-water/">11. 盛最多水的容器</a>
     * 考察频率：53
     * 核心思路：容器题最关键的是证明为什么只移动短板。因为面积由短板决定，长板内缩只会让宽度变小，只有短板换高才可能变优。
     * 面试关注点：为什么移动短板才有意义、面积公式里的宽度变化、是否能在 O(n) 内完成。
     * Tips：容器题只移动短板。
     */
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int ret = 0;
        while (right > left) {
            int area = (right - left + 1) * Math.min(height[left], height[right]);
            ret = Math.max(ret, area);
            if (height[left] > height[right]) {
                right--;
            } else {
                left++;
            }
        }
        return ret;
    }

    /**
     * 15. 三数之和
     * 力扣链接：<a href="https://leetcode.cn/problems/3sum/">15. 三数之和</a>
     * 考察频率：464
     * 核心思路：这题的主线是先排序，再固定一个数，把剩下两个数交给左右双指针。面试里重点不是暴力枚举，而是如何在移动指针时顺手完成去重。
     * 面试关注点：排序后的去重位置、固定一位后双指针为什么不会漏解，以及结果集中如何避免重复三元组。
     * Tips：记住“排序 + 固定一位 + 左右夹逼 + 连续去重”。
     */
    public List<List<Integer>> threeSum(int[] nums) {
        return null;
    }

    /**
     * 16. 最接近的三数之和
     * 力扣链接：<a href="https://leetcode.cn/problems/3sum-closest/">16. 最接近的三数之和</a>
     * 考察频率：51
     * 核心思路：做法和三数之和同源，也是排序后固定一位再双指针夹逼。区别在于这题不收集答案集合，而是持续维护当前最接近 target 的和。
     * 面试关注点：当前和与 target 的距离更新时机、相同元素是否需要跳过、双指针如何朝更优方向收缩。
     * Tips：先排序，再盯住“当前差值是否更近”。
     */
    public int threeSumClosest(int[] nums, int target) {
        return 0;
    }

    /**
     * 611. 有效三角形的个数
     * 力扣链接：<a href="https://leetcode.cn/problems/valid-triangle-number/">611. 有效三角形的个数</a>
     * 考察频率：29
     * 核心思路：先排序后固定最长边，另外两条边用双指针往中间夹。只要较短两边之和大于最长边，就能一次性结算一批合法组合。
     * 面试关注点：为什么排序后可以固定最长边、满足条件时为何能一次性累加 `right - left`、复杂度如何从三重循环降到 O(n^2)。
     * Tips：固定最长边后，`nums[left] + nums[right] > nums[i]` 就能一口气加上 `right - left`。
     */
    public int triangleNumber(int[] nums) {
        return 0;
    }

    // 进阶数组技巧

    /**
     * 189. 轮转数组
     * 力扣链接：<a href="https://leetcode.cn/problems/rotate-array/">189. 轮转数组</a>
     * 考察频率：32
     * 核心思路：轮转数组最常见的面试解法是三次翻转。先整体翻转，再分别翻转前 k 段和后半段，就能在 O(1) 额外空间内完成。
     * 面试关注点：k 大于数组长度时如何归约、三次翻转各自作用、是否还有环状替换等写法。
     * Tips：整体翻、前半翻、后半翻。
     */
    public void rotate(int[] nums, int k) {
    }

    /**
     * 31. 下一个排列
     * 力扣链接：<a href="https://leetcode.cn/problems/next-permutation/">31. 下一个排列</a>
     * 考察频率：134
     * 核心思路：这题不是乱试交换，而是先从后往前找到第一个下降点。再在后缀里找刚好比它大的最小值交换，最后把后缀翻成升序。
     * 面试关注点：下降点和交换目标的定位、后缀为什么要翻转成升序、全降序数组如何处理。
     * Tips：先找下降点，再换刚好更大的，再翻转后缀。
     */
    public void nextPermutation(int[] nums) {
    }

    /**
     * 42. 接雨水
     * 力扣链接：<a href="https://leetcode.cn/problems/trapping-rain-water/">42. 接雨水</a>
     * 考察频率：188
     * 核心思路：接雨水本质是在每个位置找左右挡板。双指针写法的解释重点是：较短一侧的上界已经确定，所以当前这一格的水量可以立刻结算。
     * 面试关注点：左右最大值的维护方式、双指针结算依据、是否能从 O(n) 空间优化到 O(1)。
     * Tips：谁矮先结算谁。
     */
    public int trap(int[] height) {
        return 0;
    }

    /**
     * 41. 缺失的第一个正数
     * 力扣链接：<a href="https://leetcode.cn/problems/first-missing-positive/">41. 缺失的第一个正数</a>
     * 考察频率：112
     * 核心思路：这题的关键不是排序，而是把值放回它应该在的位置。只要数字落在 [1, n] 范围内，就尝试把它交换到下标 value - 1 上，最后第一个位置不对的地方就是答案。
     * 面试关注点：原地换位时如何避免死循环、哪些数必须忽略、重复值和越界值如何处理。
     * Tips：值在 1 到 n 内，就尝试回到自己的坑位。
     */
    public int firstMissingPositive(int[] nums) {
        return 0;
    }
}
