package demo2;

import java.util.Scanner;

//  最大字段和
public class MaxSubarraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 用户输入
        System.out.print("请输入数组元素个数 n: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("请输入 " + n + " 个整数:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // 调用动态规划求解
        int[] result = maxSubarraySum(arr);
        System.out.println("最大子段和: " + result[0]);
        System.out.println("起始下标: " + result[1]);
        System.out.println("终止下标: " + result[2]);

        scanner.close();
    }

    public static int[] maxSubarraySum(int[] arr) {
        int maxSoFar = arr[0];  // 全局最大子段和
        int maxEndingHere = arr[0];  // 以当前元素结尾的最大子段和
        int start = 0;  // 全局最大子段的起始下标
        int end = 0;    // 全局最大子段的终止下标
        int tempStart = 0;  // 临时起始下标

        // 动态规划遍历
        for (int i = 1; i < arr.length; i++) {
            if (maxEndingHere + arr[i] > arr[i]) {
                maxEndingHere = maxEndingHere + arr[i];
            } else {
                maxEndingHere = arr[i];
                tempStart = i;  // 更新临时起始点
            }

            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        return new int[]{maxSoFar, start, end};
    }
}