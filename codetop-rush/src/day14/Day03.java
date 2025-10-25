package day14;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/10/24 21:25
 */
public class Day03 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int index = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[index--] = nums1[i--];
            } else {
                nums1[index--] = nums2[j--];
            }
        }
        while (j >= 0) {
            nums1[index--] = nums2[j--];
        }
    }

    public void quick(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        sort(nums, 0, nums.length - 1);
    }

    private void sort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int pivot = nums[left];
        int l = left, r = right;
        while (r > l) {
            while (r > l && nums[r] >= pivot) {
                r--;
            }
            nums[l] = nums[r];
            while (r > l && nums[l] <= pivot) {
                l++;
            }
            nums[r] = nums[l];
        }
        nums[l] = pivot;

        sort(nums,left,l-1);
        sort(nums,l+1,right);
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        Day03 day03 = new Day03();
        day03.quick(arr);
        for (int n : arr){
            System.out.print(n + " ");
        }
    }
}

