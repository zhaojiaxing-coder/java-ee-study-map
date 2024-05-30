public class Sort {  // 都是从小到大排序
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
        while(gap > 1){
            gap /= 2;
            Shell(array,gap);
        }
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

}
