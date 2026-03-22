import java.util.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2026/3/22 14:39
 */
public class 哈希表 {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int n = target-nums[i];
            if (map.containsKey(n)){
                return new int[]{i,map.get(n)};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1, -1};
    }


    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums1){
            set.add(n);
        }
        HashSet<Integer> result = new HashSet<>();
        for (int n : nums2){
            if (set.contains(n)){
                result.add(n);
            }
        }
        int[] ret = new int[result.size()];
        int index = 0;
        for (int n : result){
            ret[index++] = n;
        }
        return ret;
    }

    public int inventoryManagement(int[] stock) {
        // 候选元素
        int candidate = stock[0];
        // 投票计数
        int count = 1;

        for (int i = 1; i < stock.length; i++) {
            if (count == 0) {
                // 计数为0时，更换候选元素
                candidate = stock[i];
                count = 1;
            } else if (stock[i] == candidate) {
                // 相同元素，计数+1
                count++;
            } else {
                // 不同元素，计数-1
                count--;
            }
        }
        // 题目保证存在多数元素，直接返回候选
        return candidate;
    }

    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ret = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            // 已存在说明是重复元素，直接加入结果
            if (!set.add(n)) { // add返回false表示元素已存在
                ret.add(n);
            }
        }
        return ret;
    }

    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        return 0;
    }

    public int longestConsecutive(int[] nums) {
        return 0;
    }


}

