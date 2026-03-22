import java.util.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2026/3/22 14:39
 */

/**
 * 刷题定位：哈希查找、去重计数、线性扫描和前缀和模板。
 * 本章刷题顺序：查补集 -> 去重/交集 -> 计数/投票 -> 序列扫描 -> 前缀和。
 */
public class 哈希表 {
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



    public int longestConsecutive(int[] nums) {
        return 0;
    }



    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        return 0;
    }
}
