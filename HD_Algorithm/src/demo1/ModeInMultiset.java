package demo1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ModeInMultiset {

    public static class ModeResult {
        int mode;
        int count;

        ModeResult(int mode, int count) {
            this.mode = mode;
            this.count = count;
        }
    }

    public static ModeResult findMode(int[] arr) {
        return findMode(arr, 0, arr.length - 1);
    }

    private static ModeResult findMode(int[] arr, int left, int right) {
        if (left == right) {
            return new ModeResult(arr[left], 1); // 只有一个元素
        }

        int mid = (left + right) / 2;
        ModeResult leftResult = findMode(arr, left, mid);
        ModeResult rightResult = findMode(arr, mid + 1, right);

        if (leftResult.mode == rightResult.mode) {
            return new ModeResult(leftResult.mode, leftResult.count + rightResult.count);
        }

        // 统计众数
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int i = left; i <= right; i++) {
            countMap.put(arr[i], countMap.getOrDefault(arr[i], 0) + 1);
        }

        int mode = arr[left];
        int maxCount = 0;

        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mode = entry.getKey();
            }
        }

        return new ModeResult(mode, maxCount);
    }

//    1 2 2 7 2 7 5
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入元素个数: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("请输入元素（用空格分隔）:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        ModeResult result = findMode(arr);

        if (result.count > 1) {
            System.out.println("众数: " + result.mode + ", 重数: " + result.count);
        } else {
            System.out.println("没有众数（所有元素出现次数相同）。");
        }

        scanner.close(); // 关闭Scanner
    }
}
