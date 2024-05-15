package Demo;

import java.util.ArrayList;
import java.util.List;

public class BinaryTree {
    static class TreeNode{
        public char val;
        public TreeNode left;// 左孩子
        public TreeNode right;// 右孩子

        public TreeNode(char val) {
            this.val = val;
        }
    }

    public TreeNode root; // 根节点
    public int size;

//    创建 二叉树
    public TreeNode createTree() {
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
    }

    public void preOrder(TreeNode root){
//        前序遍历   根 左 右
        if (root == null) return;
        System.out.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public void inOrder(TreeNode root){
//        中序遍历  左 中 右
        if (root == null){
            return;
        }
        inOrder(root.left);//递归遍历左子树
        System.out.print(root.val+" ");
        inOrder(root.right);//递归遍历右子树
    }

    public void postOrder(TreeNode root){
//        后序遍历  左 右 根
        if (root == null) return ;
        postOrder(root.left);
        postOrder(root.left);
        System.out.print(root.val+" ");
    }

//    力扣 144 二叉树的前序遍历 根 左 右
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ret = new ArrayList<>();
        if (root == null) return ret;
        ret.add((int) root.val);
        List<Integer> leftOrder = preorderTraversal(root.left);
        ret.addAll(leftOrder);
        List<Integer> rightOrder = preorderTraversal(root.right);
        ret.addAll(rightOrder);
        return ret;
    }

//    力扣 94 二叉树 中序遍历  左 中 右
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ret = new ArrayList<>();
        if (root == null){
            return ret;
        }
        List<Integer> leftTree = inorderTraversal(root.left);
        ret.addAll(leftTree);// addAll 是 添加整个集合
        ret.add((int) root.val);
        List<Integer> rightTree = inorderTraversal(root.right);
        ret.addAll(rightTree);
        return ret;
    }

//    力扣 145 二叉树 后序遍历  左 右 根
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ret = new ArrayList<>();
        if (root == null){
            return ret;
        }
        ret.addAll(postorderTraversal(root.left));
        ret.addAll(postorderTraversal(root.right));
        ret.add((int) root.val);
        return ret;
    }

    // 获取树中节点的个数
    public int nodeSize(TreeNode root){
//        使用前序遍历
        if (root == null){
            return 0;
        }
        size++;
        nodeSize(root.left);
        nodeSize(root.right);
        return size;
    }

}


