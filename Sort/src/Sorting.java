public class Sorting {  // 都是从小到大排序
//    直接插入排序
//    适用于 待排序序列 基本有序      越有序 排序越快
    public static void insertSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int t = array[i]; // 待插入的值
            int j = i - 1; // 表示已排好序区域的元素索引
            while (j >= 0) {
                if (t < array[j]) {
                    array[j + 1] = array[j]; // 将大于 t 的元素向后移动一位
                } else {
                    break; // 找到正确的位置，跳出循环
                }
                j--;
            }
            array[j + 1] = t; // 将 t 插入到正确的位置
        }
    }

//    希尔排序(缩小增量排序)  是插入排序的优化版
    public static void ShellSort(int[] array){
        int gap = array.length;
        while(gap > 1){ // 最后变成一组
            gap /= 2;   // gap表示间隔 步长
            Shell(array,gap);
        }
        Shell(array, 1); // 最后对整个数组进行一次gap为1的插入排序，以确保数组完全有序
    }

    public static void Shell(int[] array,int gap){
        for (int i = gap; i < array.length; i++) {
            int temp = array[i];
            int j = i - gap;
            while(j >= 0){
                if (array[j] > temp){
                    array[j + gap] = array[j];
                } else {
                    break;
                }
                j -= gap;
            }
            array[j + gap] = temp;
        }
    }


    //    冒泡排序
    public static void bubbleSort(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void shellsort1(int[] arr){
        int gap = arr.length;
        while(gap > 1){//直到最后变成一组
            gap /= 2;
            shell1(arr,gap);
        }
        shell1(arr,1);
    }
    public static void shell1(int[] arr,int gap){
        for (int i = gap; i < arr.length; i++) {
            int temp = arr[i];
            int j = i - gap;
            while (j >= 0 && arr[j] > temp) { // 如果当前位置的元素大于temp，则需要将其后移
                arr[j + gap] = arr[j]; // 将元素向后移动gap步
                j -= gap;
            }
//            此时找到合适的位置插入temp
            arr[j + gap] = temp;
        }
    }
}
