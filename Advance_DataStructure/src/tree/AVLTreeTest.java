package tree;

/**
 * @ClassName AVLTreeTest
 * @Description 测试 AVL
 * @Author ZJX
 * @Date 2024/8/25 16:29
 * @Version 1.0
 */
public class AVLTreeTest {
    public static void main(String[] args) {
        AVLTree avlTree = new AVLTree();
        avlTree.insert(16);
        avlTree.insert(3);
        avlTree.insert(7);
        avlTree.insert(11);
        avlTree.insert(26);
        avlTree.insert(18);
        avlTree.insert(14);
        avlTree.insert(15);
        System.out.println(avlTree.isAVLTree());
    }
}
