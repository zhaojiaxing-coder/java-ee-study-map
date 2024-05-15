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
//        使用前序遍历 / 树的节点 = 左子树节点 + 右子树节点 + 1
        if (root == null){
            return 0;
        }
        size++;
        nodeSize(root.left);
        nodeSize(root.right);
        return size;
    }

    // 获取叶子节点的个数
    public int getLeafNodeCount(TreeNode root){
//        叶子节点: 度为 0的节点
//        度: 子树的个数
        if (root == null){
            return 0;
        }
        if (root.right == null && root.left == null){
            return 1;
        }
        return getLeafNodeCount(root.left)+getLeafNodeCount(root.right);
    }

    // 获取第 K 层节点的个数
    public int getKLevelNodeCount(TreeNode root,int k){
        if (root == null || k < 1){
            return 0;
        }
        if (k == 1){
            return 1;
        }

        // 递归计算左子树和右子树中第 k-1 层的节点个数
//        当 k = 1 时递归结束
        return getKLevelNodeCount(root.left,k-1) + getKLevelNodeCount(root.right,k-1);
    }

    // 获取二叉树的高度
    public int getHeight(TreeNode root){
//        二叉树的高度就是 最大层数
        if (root == null){
            return 0;
        }

        // 递归计算左子树和右子树的高度
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        // 当前节点的高度是左子树和右子树高度的最大值加 1(根节点高度)
        return Math.max(leftHeight, rightHeight) + 1;
    }

}


