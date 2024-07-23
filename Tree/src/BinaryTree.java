import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @ClassName BinaryTree
 * @Description TODO
 * @Author ZJX
 * @Date 2024/7/23 22:49
 * @Version 1.0
 */
public class BinaryTree {
    static class TreeNode{
        public char val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(char val) {
            this.val = val;
        }
    }

//    穷举方式创建二叉树
    public TreeNode createTree(){
        TreeNode A = new TreeNode('A');
        TreeNode B = new TreeNode('B');
        TreeNode C = new TreeNode('C');
        TreeNode D = new TreeNode('D');
        TreeNode E = new TreeNode('E');
        TreeNode F = new TreeNode('F');
        TreeNode G = new TreeNode('G');
        TreeNode H = new TreeNode('H');
        A.left = B;
        A.right = C;
        B.left = D;
        B.right = E;
        C.left = F;
        C.right = G;
        E.right = H;
        return A;
/*
        A
       / \
      B   C
     / \ / \
    D  E F  G
         \
          H
*/
    }

    // 前序遍历
    void preOrder(TreeNode root){
//        空树直接返回
        if (root == null){
            return ;
        }
        System.out.print(root.val+" "); // 打印根节点
        preOrder(root.left); // 遍历左子树
        preOrder(root.right); // 遍历右子树
    }
    // 中序遍历
    void inOrder(TreeNode root){
//        中序遍历 : 左 根 右
        if (root == null){
            return ;
        }
        inOrder(root.left);
        System.out.print(root.val+" ");
        inOrder(root.right);
    }
    // 后序遍历
    void postOrder(TreeNode root){
//        后序遍历: 左 右 根
        if (root == null){
            return ;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val+" ");
    }

   /*
    * @param root:
     * @return java.util.List<java.lang.Integer>
    * @author: ZJX
    * @description: 将前序遍历的结果存储在 List里面
    * @date: 2024/7/23 23:56
    */
   public List<Integer> preorderTraversal(TreeNode root) {
       LinkedList<Integer> list = new LinkedList<>();
       if (root == null){
           return list;
       }
       list.add((int)root.val);
       List<Integer> leftTree =  preorderTraversal(root.left);
       list.addAll(leftTree);
       List<Integer> rightTree =  preorderTraversal(root.right);
       list.addAll(rightTree);
       return list;
   }

    // 获取树中节点的个数
    int size(TreeNode root){

    }

    // 获取叶子节点的个数
    int getLeafNodeCount(TreeNode root){

    }

    // 子问题思路-求叶子结点个数
// 获取第K层节点的个数
    int getKLevelNodeCount(TreeNode root,int k){

    }

    // 获取二叉树的高度
    int getHeight(TreeNode root){

    }

    // 检测值为value的元素是否存在
    TreeNode find(TreeNode root, int val){

    }

    //层序遍历
    void levelOrder(TreeNode root){

    }

    // 判断一棵树是不是完全二叉树
    boolean isCompleteTree(TreeNode root){

    }

}
