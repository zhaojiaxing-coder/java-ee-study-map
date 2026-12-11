import countingsort.CountingSort;
import merge.MergeSort;
import quicksort.quickSorting;

import java.util.Arrays;
import java.util.Random;

/**
 * 排序算法对比：同一组数据分别跑插入、归并、快速（两种实现）与计数排序，
 * 输出耗时并校验结果一致。直接运行 main 即可。
 */
public class SortBenchmark {

    private static final int SIZE = 20_000;
    private static final int BOUND = 10_000;

    public static void main(String[] args) {
        int[] base = new Random(42).ints(SIZE, 0, BOUND).toArray();
        int[] expected = base.clone();
        Arrays.sort(expected);

        check("插入排序", base, expected, Sorting::insertSort);
        check("归并排序", base, expected, MergeSort::mergeSort);
        check("快速排序（QuickSort）", base, expected, a -> QuickSort.quickSort(a, 0, a.length - 1));
        check("快速排序（三数取中）", base, expected, quickSorting::quickSort);
        check("计数排序", base, expected, CountingSort::countsort);
    }

    private static void check(String name, int[] base, int[] expected, Sorter sorter) {
        int[] data = base.clone();
        long start = System.nanoTime();
        sorter.sort(data);
        long ms = (System.nanoTime() - start) / 1_000_000;
        if (!Arrays.equals(data, expected)) {
            throw new AssertionError(name + " 结果不正确");
        }
        System.out.printf("%-18s %6d ms%n", name, ms);
    }

    @FunctionalInterface
    private interface Sorter {
        void sort(int[] data);
    }
}
