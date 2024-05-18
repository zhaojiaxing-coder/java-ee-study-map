package Demo5;

import java.util.GregorianCalendar;

public class BinaryTree {
    static class TreeNode{
        private char val;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(char val) {
            this.val = val;
        }

        public TreeNode root; // 根节点
    }


    /*
        A
       / \
      B   C
     / \ / \
    D  E F  G
        \
         H
*/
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

//    求二叉树高度
    public int getHeighter(TreeNode root){
        if (root == null){
            return 0;
        }

//        二叉树高度是左右子树的较大值加一( 根节点 )
        return Math.max(getHeighter(root.left),getHeighter(root.right)) + 1;
    }
}
