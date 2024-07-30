package practise;

import java.util.PriorityQueue;

/**
 * @ClassName Demo
 * @Description  实现小根堆的基本操作
 * @Author ZJX
 * @Date 2024/7/29 7:45
 * @Version 1.0
 */
public class Demo {
    public static void main(String[] args) {
        int[] arr = { 27,15,19,18,28,34,65,49,25,37 };
        Heap heap = new Heap();
        heap.initElem(arr);
        heap.createHeap();
        heap.add(1);
        heap.poll();


        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(); // 集合类
        priorityQueue.add(1);
        priorityQueue.add(5);
        priorityQueue.add(3);
        priorityQueue.add(9);
        System.out.println(priorityQueue.poll()); //1
        System.out.println(priorityQueue.poll()); // 3
    }

    /*
     * @param arr:
     * @param k:
     * @return int[]
     * @author: ZJX
     * @description:  力扣  最小k个数
     * @date: 2024/7/30 16:50
     */
    public int[] smallestK(int[] arr, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            priorityQueue.add(arr[i]);
        }

        int[] ret = new int[k];
        for (int i = 0; i < k; i++) {
            ret[i] = priorityQueue.poll();
        }
        return ret;
    }
}
