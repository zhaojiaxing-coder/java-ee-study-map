package demo1;

public class MaxSubarraySum {

    public static int maxSubarraySum(int[] arr) {
        return maxSubarraySum(arr, 0, arr.length - 1);
    }

    private static int maxSubarraySum(int[] arr, int left, int right) {
        if (left == right) {
            return Math.max(0, arr[left]); // 只有一个元素
        }

        int mid = (left + right) / 2;
        int leftSum = maxSubarraySum(arr, left, mid);
        int rightSum = maxSubarraySum(arr, mid + 1, right);
        int crossSum = maxCrossingSum(arr, left, mid, right);

        return Math.max(leftSum, Math.max(rightSum, crossSum));
    }

    private static int maxCrossingSum(int[] arr, int left, int mid, int right) {
        int leftMax = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = mid; i >= left; i--) {
            sum += arr[i];
            leftMax = Math.max(leftMax, sum);
        }

        int rightMax = Integer.MIN_VALUE;
        sum = 0;

        for (int i = mid + 1; i <= right; i++) {
            sum += arr[i];
            rightMax = Math.max(rightMax, sum);
        }

        return leftMax + rightMax;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 11, -4, 13, -5, -2};
        System.out.println("最大子段和: " + maxSubarraySum(arr));
    }
}
