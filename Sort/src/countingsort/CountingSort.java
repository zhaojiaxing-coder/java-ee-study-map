package countingsort;

/**
 * @ClassName CountingSort
 * @Description 计数排序 用于 指定范围的数据  稳定的
 * @Author ZJX
 * @Date 2024/9/10 18:12
 * @Version 1.0
 */
public class CountingSort {
    public static void sort(int[] arr){
        int max = arr[0];
        int min = arr[0];

//        循环找到数组中最大值与最小值
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
            if (arr[i] < min){
                min = arr[i];
            }
        }

//        计数数组存放着每个数据出现的次数
        int[] count = new int[max - min + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - min]++;
        }

        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0){
                arr[index++] = i + min;
                count[i]--;
            }
        }

    }
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1, 7, 9, 5};
        sort(arr);
        System.out.println("排序后的数组: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
