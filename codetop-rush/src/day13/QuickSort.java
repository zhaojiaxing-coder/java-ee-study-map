package day13;

/**
 * @author ZJX
 * @version 1.0
 * @descption 快速排序
 * @since 2025/10/22 23:18
 */
public class QuickSort {
    public static void quickSort(int[] arr) {
        // 待实现：处理边界条件，调用递归排序方法
        if (arr == null || arr.length <= 1) {
            return;
        }
        pitFillQuickSort(arr, 0, arr.length - 1);
    }

    public static void pitFillQuickSort(int[] array, int start, int end) {
        if (start >= end) {
            return;
        }

        int pivot = array[start];
        int left = start;
        int right = end;


        while (left < right) {
            while (left < right && array[right] >= pivot) {
                right--;
            }

            array[left] = array[right];
            while (left < right && array[left] <= pivot) {
                left++;
            }
            array[right] = array[left];
        }
        array[left] = pivot;

        pitFillQuickSort(array, start, left - 1);
        pitFillQuickSort(array, left + 1, end);
    }

    public static void main(String[] args) {
        // 测试用例
        int[] arr = {5, 2, 9, 1, 7, 6, 3, 8};
        quickSort(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

