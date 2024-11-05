package demo1;

import java.util.Scanner;

public class MaxSubarraySum {

//    -2 11 -4 13 -5 -2
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入数组的长度: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("请输入数组元素（用空格分隔）:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        Result result = maxSubarraySum(arr);
        if (result.maxSum > 0) {
            System.out.println("最大子段和: " + result.maxSum);
            System.out.println("起始下标: " + result.startIndex);
            System.out.println("终止下标: " + result.endIndex);
        } else {
            System.out.println("数组中所有元素均为负数，最大子段和为0。");
        }

        scanner.close(); // 关闭Scanner
    }

    public static Result maxSubarraySum(int[] arr) {
        return maxSubarraySum(arr, 0, arr.length - 1);
    }

    private static Result maxSubarraySum(int[] arr, int left, int right) {
        if (left == right) {
            return new Result(Math.max(0, arr[left]), left, left); // 只有一个元素
        }

        int mid = (left + right) / 2;
        Result leftResult = maxSubarraySum(arr, left, mid);
        Result rightResult = maxSubarraySum(arr, mid + 1, right);
        Result crossResult = maxCrossingSum(arr, left, mid, right);

        // 比较结果并返回最大
        if (leftResult.maxSum >= rightResult.maxSum && leftResult.maxSum >= crossResult.maxSum) {
            return leftResult;
        } else if (rightResult.maxSum >= leftResult.maxSum && rightResult.maxSum >= crossResult.maxSum) {
            return rightResult;
        } else {
            return crossResult;
        }
    }

    private static Result maxCrossingSum(int[] arr, int left, int mid, int right) {
        int leftMax = Integer.MIN_VALUE;
        int sum = 0;
        int startIndex = mid;

        for (int i = mid; i >= left; i--) {
            sum += arr[i];
            if (sum > leftMax) {
                leftMax = sum;
                startIndex = i; // 更新起始下标
            }
        }

        int rightMax = Integer.MIN_VALUE;
        sum = 0;
        int endIndex = mid + 1;

        for (int i = mid + 1; i <= right; i++) {
            sum += arr[i];
            if (sum > rightMax) {
                rightMax = sum;
                endIndex = i; // 更新终止下标
            }
        }

        return new Result(leftMax + rightMax, startIndex, endIndex);
    }

    // 存储最大子段和及起始、终止下标的类
    static class Result {
        int maxSum;
        int startIndex;
        int endIndex;

        Result(int maxSum, int startIndex, int endIndex) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }
    }
}
