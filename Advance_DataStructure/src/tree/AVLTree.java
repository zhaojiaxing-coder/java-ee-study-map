package tree;

import org.omg.CORBA.INTERNAL;

/**
 * @ClassName AVLTree
 * @Description  学习 AVL树
 * @Author ZJX
 * @Date 2024/8/22 22:34
 * @Version 1.0
 */
public class AVLTree {

    static class TreeNode{
//        孩子双亲表示法
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode parent;
        public int balanceFactor; // 平衡因子

        public TreeNode(int val){
            this.val = val;
            this.balanceFactor = 0; // 初始化平衡因子为0
        }
    }

    public TreeNode root;  // 根节点

}
