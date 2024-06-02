package Demo1;

import java.util.Scanner;

import static Demo1.MyArrayList.revolveRight;
import static Demo1.MyArrayList.revolveRight1;

public class Test1 {
    public static void main(String[] args) {
        int[] arr = {1,4,7,9,12};
        MyArrayList myArrayList = new MyArrayList(arr);
//        myArrayList.insert(20);
//        myArrayList.insert(3);
//        myArrayList.insert(0);
//        myArrayList.display();
//        myArrayList.reserve();
//        myArrayList.display();

        System.out.println("请输入右移的步数 k：");
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();

        int[] result = revolveRight(arr, k);

        System.out.println("右移后的数组：");
        for (int num : result) {
            System.out.print(num + " ");
        }
        scanner.close();
    }
}
