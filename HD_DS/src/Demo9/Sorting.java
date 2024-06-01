package Demo9;


public class Sorting {
    public static void quickSort(int[] array){
        quick(array,0,array.length-1);
    }

    private static void quick(int[] array, int start, int end) {
        if (start >= end){
            return ;
        }
        int pivotIndex = partition(array,start,end); // 轴点 作为基准
    }

    private static int partition(int[] array, int start, int end){

    }
}
