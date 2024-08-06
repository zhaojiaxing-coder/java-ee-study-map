import binarysearchtree.BinarySearchTree;

/**
 * @ClassName Test
 * @Description  Map & Set
 * @Author ZJX
 * @Date 2024/8/5 22:00
 * @Version 1.0
 */
public class Test {
    public static void main(String[] args) {
        BinarySearchTree binarySearchTree = new BinarySearchTree();
        int[] arr = {5,12,3,2,11,15};
        for (int i = 0; i < arr.length; i++) {
            binarySearchTree.insert(arr[i]);
        }
        System.out.println(binarySearchTree.search(3));

    }
}
