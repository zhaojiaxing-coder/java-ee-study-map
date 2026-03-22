import java.util.*;


/**
 * 刷题定位：哈希查找、去重计数、线性扫描和前缀和模板。
 * 本章刷题顺序：查补集 -> 去重/交集 -> 计数/投票 -> 序列扫描 -> 前缀和。
 */
public class 哈希表 {
    // 查补集与交集

    /**
     * 1. 两数之和
     * 力扣链接：<a href="https://leetcode.cn/problems/two-sum/">1. 两数之和</a>
     * 考察频率：294
     * 核心思路：这题最典型的切法就是边遍历边查补集。当前数如果之前已经把 target - nums[i] 存进哈希表，答案就能立刻确定，不需要二重枚举。
     * 面试关注点：为什么哈希表里要先查后放、返回下标而不是数值、若存在重复元素是否会覆盖正确答案。
     * Tips：两数之和的母题思路就是“查补集”。
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int n = target - nums[i];
            if (map.containsKey(n)) {
                return new int[]{i, map.get(n)};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }



    /**
     * 349. 两个数组的交集
     * 力扣链接：<a href="https://leetcode.cn/problems/intersection-of-two-arrays/">349. 两个数组的交集</a>
     * 考察频率：24
     * 核心思路：先把一个数组放进哈希集合，另一个数组遍历时只做是否存在的判断。为了保证结果去重，再额外用一个结果集合收集命中的值。
     * 面试关注点：交集结果是否需要去重、为什么用 Set 比 List 更合适、从集合转数组时顺序不固定是否影响答案。
     * Tips：交集题先想“一个集合判存在，另一个集合去重结果”。
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums1) {
            set.add(n);
        }
        HashSet<Integer> result = new HashSet<>();
        for (int n : nums2) {
            if (set.contains(n)) {
                result.add(n);
            }
        }
        int[] ret = new int[result.size()];
        int index = 0;
        for (int n : result) {
            ret[index++] = n;
        }
        return ret;
    }



    // 判重与计数

    /**
     * 442. 数组中重复的数据
     * 力扣链接：<a href="https://leetcode.cn/problems/find-all-duplicates-in-an-array/">442. 数组中重复的数据</a>
     * 考察频率：42
     * 核心思路：当前写法是用哈希集合记录已经出现过的数字，再次遇到时就加入答案。这个版本很适合面试先快速讲清楚思路，再补充原地标记的进阶优化。
     * 面试关注点：集合判重的时间复杂度、结果中是否会重复加入同一个数字、题目进阶要求的 O(1) 额外空间该如何进一步优化。
     * Tips：判重题先问自己：我要的是“是否见过”还是“出现次数”。
     */
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ret = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            if (!set.add(n)) {
                ret.add(n);
            }
        }
        return ret;
    }



    /**
     * 100310. 数组中出现次数超过一半的数字
     * 力扣链接：<a href="https://leetcode.cn/problems/shu-zu-zhong-chu-xian-ci-shu-chao-guo-yi-ban-de-shu-zi-lcof/">100310. 数组中出现次数超过一半的数字</a>
     * 考察频率：24
     * 核心思路：这题的高频做法是摩尔投票。把相同元素看成支持票、不同元素看成相互抵消，最后保留下来的候选值就是超过一半的那个数。
     * 面试关注点：为什么抵消之后多数元素仍能留下来、candidate 和 count 分别代表什么、如果题目不保证存在多数元素是否需要二次校验。
     * Tips：多数元素题优先想到“摩尔投票，相同加一，不同抵消”。
     */
    public int inventoryManagement(int[] stock) {
        int candidate = stock[0];
        int count = 1;

        for (int i = 1; i < stock.length; i++) {
            if (count == 0) {
                candidate = stock[i];
                count = 1;
            } else if (stock[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }



    /**
     * 347. 前 K 个高频元素
     * 力扣链接：<a href="https://leetcode.cn/problems/top-k-frequent-elements/">347. 前 K 个高频元素</a>
     * 考察频率：38
     * 核心思路：放在哈希表这一章时，重点不在堆本身，而在“先把频次统计层单独抽出来”。先用 map 建好 `数字 -> 次数` 的映射，后续不管接堆还是桶，都是在这张频次表上做二次筛选。
     * 面试关注点：频次表为什么是这题的第一步、`数字本身` 和 `出现次数` 这两个维度有没有分离清楚、如果后续改成桶排序是否仍然建立在同一份统计结果上。
     * Tips：这题在哈希表视角下先别急着想堆，先把 `value -> freq` 这层建对。
     */
    public int[] topKFrequent(int[] nums, int k) {
        return new int[0];
    }



    // 序列与前缀和

    /**
     * 128. 最长连续序列
     * 力扣链接：<a href="https://leetcode.cn/problems/longest-consecutive-sequence/">128. 最长连续序列</a>
     * 考察频率：89
     * 核心思路：这题的关键不是排序，而是先把所有值放进集合，再只从每段连续序列的起点开始向后扩张。这样每个数字最多被扫描一次，整体复杂度才能做到 O(n)。
     * 面试关注点：为什么必须只从起点开始枚举、如何避免重复扫描同一段连续区间、排序解法为什么不满足进阶要求。
     * Tips：连续序列题先判断“当前数是不是一段的起点”。
     */
    public int longestConsecutive(int[] nums) {
        // 边界条件：空数组直接返回0
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // 1. 将所有元素存入HashSet，去重+快速查找
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int maxLength = 0; // 记录最长连续序列长度

        // 2. 遍历每个元素，只从序列起点开始统计
        for (int num : numSet) {
            // 关键：判断当前数是否是序列起点（num-1不存在）
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1; // 当前序列长度，至少包含自己

                // 3. 向后扩张，统计连续序列长度
                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }

                // 更新最长长度
                maxLength = Math.max(maxLength, currentLength);
            }
        }

        return maxLength;
    }



    /**
     * 560. 和为 K 的子数组
     * 力扣链接：<a href="https://leetcode.cn/problems/subarray-sum-equals-k/">560. 和为K的子数组</a>
     * 考察频率：77
     * 核心思路：把题目转成前缀和差值问题。若当前位置前缀和为 sum，只要之前出现过 sum - k，就说明中间这段子数组的和恰好是 k。
     * 面试关注点：哈希表里为什么存“前缀和出现次数”而不是下标、初始为什么要先放一个前缀和 0、数组含负数时为什么不能直接套滑动窗口。
     * Tips：子数组和等于 k，先写公式：pre[j] - pre[i] = k。
     */
    public int subarraySum(int[] nums, int k) {
        // 哈希表：key=前缀和，value=该前缀和出现的次数
        HashMap<Integer, Integer> map = new HashMap<>();
        // 初始化：前缀和0出现1次（对应preSum[0]=0）
        map.put(0, 1);

        int count = 0; // 记录满足条件的子数组数量
        int preSum = 0; // 当前前缀和（无需数组，用变量滚动计算，节省空间）

        for (int num : nums) {
            // 1. 计算当前前缀和（滚动更新，等价于preSum[i]）
            preSum += num;

            // 2. 核心：找之前出现过的「preSum - k」的次数，累加到count
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }

            // 3. 将当前前缀和存入哈希表（次数+1）
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }
}
