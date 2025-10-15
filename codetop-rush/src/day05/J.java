package day05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/10/12 20:23
 */
public class J {
    // 三数之和   排序 + 双指针
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ret = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int l = i + 1, r = nums.length - 1;
            while (r > l) {
                int sum = nums[l] + nums[r] + nums[i];
                if (sum == 0) {
                    ret.add(Arrays.asList(nums[l], nums[i], nums[r]));
                    while (r > l && nums[l] == nums[l + 1]) l++;
                    while (r > l && nums[r] == nums[r - 1]) r--;
                    l++;
                    r--;
                } else if (sum > 0) {
                    r--;
                } else {
                    l++;
                }
            }
        }
        return ret;
    }
}

