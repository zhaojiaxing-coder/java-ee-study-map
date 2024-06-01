package Demo9;

public class Sorting {
    private static int comparisons;
    private static int movements;

    public static void quickSort(int[] array, int start, int end) {
        if (start >= end) {
            return;
        }
        int pivotIndex = partition(array, start, end);

        quickSort(array, start, pivotIndex);
        quickSort(array, pivotIndex + 1, end);
    }

    private static int partition(int[] array, int low, int high) {
        int pivot = array[low]; // 将第一个元素作为基准
        int start = low;
        int right = high;

        while (start < right) {
            // 从右向左找第一个小于基准的元素
            while (start < right && array[right] >= pivot) {
                right--;
                comparisons++;
            }
            // 找到后交换
            if (start < right) {
                array[start] = array[right];
                start++;
                movements++;
            }

            // 从左往右找第一个大于基准的元素
            while (start < right && array[start] <= pivot) {
                start++;
                comparisons++;
            }
            // 找到后交换
            if (start < right) {
                array[right] = array[start];
                right--;
                movements++;
            }
        }

        // 将基准元素放到最终位置
        array[start] = pivot;
        movements++;
        return start;
    }

    public static void mergeSort(int[] array, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        // 递归排序左半部分
        mergeSort(array, start, mid);
        // 递归排序右半部分
        mergeSort(array, mid + 1, end);

        // 合并
        merge(array, start, mid, end);
    }

    private static void merge(int[] array, int start, int mid, int end) {
        int start1 = start;
        int start2 = mid + 1;

        int[] tempArr = new int[end - start + 1];
        int k = 0; // 临时数组的索引下标

        // 排序 合并到临时数组
        while (start1 <= mid && start2 <= end) {
            comparisons++;
            if (array[start1] <= array[start2]) {
                tempArr[k] = array[start1];
                start1++;
            } else {
                tempArr[k] = array[start2];
                start2++;
            }
            k++;
            movements++;
        }

        // 处理剩余的数组
        while (start1 <= mid) {
            tempArr[k++] = array[start1++];
            movements++;
        }
        while (start2 <= end) {
            tempArr[k++] = array[start2++];
            movements++;
        }

        // 将临时数组的元素 赋值回原数组
        for (int i = 0; i < tempArr.length; i++) {
            array[i + start] = tempArr[i];
            movements++;
        }
    }

    public static SortingStatistics quickSortWithStats(int[] array) {
        comparisons = 0;
        movements = 0;
        quickSort(array, 0, array.length - 1);
        return new SortingStatistics(comparisons, movements);
    }

    public static SortingStatistics mergeSortWithStats(int[] array) {
        comparisons = 0;
        movements = 0;
        mergeSort(array, 0, array.length - 1);
        return new SortingStatistics(comparisons, movements);
    }
}

class SortingStatistics {
    public int comparisons;
    public int movements;

    public SortingStatistics(int comparisons, int movements) {
        this.comparisons = comparisons;
        this.movements = movements;
    }

    @Override
    public String toString() {
        return "Comparisons: " + comparisons + ", Movements: " + movements;
    }
}
