package tree;

//   二叉搜索树 → AVL树（高度平衡的二叉搜索树） → 红黑树（通过减少旋转操作来优化平衡）


import java.util.Random;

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

//        平衡因子 = 左子树深度 - 右子树深度
        public int balanceFactor;

        public TreeNode(int val){
            this.val = val;
        }
    }

    public TreeNode root;  // 根节点

    /*
     * @param val:
      * @return void
     * @author: ZJX
     * @description: AVL树 插入
     * @date: 2024/8/23 19:02
     */
    public void insert(int val){

//        1. 先按照二叉搜索树的方式插入
        if (root == null){
            root = new TreeNode(val);
            return;
        }

        // 从根节点开始插入
        TreeNode cur = root;
        TreeNode parent = null;

//        遍历树 找到要插入的位置
        while(cur != null){
            parent = cur;
            if (cur.val > val){
//                小于根节点 进入左子树
                cur = cur.left;
            } else if (cur.val < val) {
//                大于根节点 进入右子树
                cur = cur.right;
            } else {
//                值相等
                return;
            }
        }

//         创建新节点并连接到父节点
        TreeNode node = new TreeNode(val);
        node.parent = parent;

        if (parent.val > node.val){
            parent.left = node;
        } else {
            parent.right = node;
        }

//         2. 再根据平衡因子 对树进行调整
        balanceTreeAfterInsertion(node);

    }


//     插入后从新节点开始向上调整平衡
    /*
     * @param node:
      * @return void
     * @author: ZJX
     * @description: 在插入节点后，从新插入的节点开始，向上逐级检查并调整树的平衡。
     *               它确保整个树在插入节点后仍然是平衡的。
     * @date: 2024/8/23 22:40
     */
    private void balanceTreeAfterInsertion(TreeNode node) {
        TreeNode cur = node;

        while (cur != null) {
            // 更新当前节点的平衡因子
            updateBalanceFactor(cur);

            // 检查当前节点是否失衡
            if (cur.balanceFactor > 1 || cur.balanceFactor < -1) {
                // 失衡时进行旋转调整
                cur = balance(cur);
            }

            // 向上回溯到父节点
            cur = cur.parent;
        }
    }


    /*
     * @param node:
      * @return void
     * @author: ZJX
     * @description: 计算并更新给定节点的平衡因子。
       *             平衡因子是AVL树中用来衡量节点左右子树高度差的指标。
     * @date: 2024/8/23 22:41
     */
    private void updateBalanceFactor(TreeNode node) {
        if (node != null) {
            node.balanceFactor = height(node.right) - height(node.left);
        }
    }

//    递归计算树的高度
    private int height(TreeNode root){
        if (root == null){
            return 0;
        }

        return 1 + Math.max(height(root.left),height(root.right));
    }

    /*
     * @param node:
      * @return tree.AVLTree.TreeNode
     * @author: ZJX
     * @description: 根据节点的平衡因子决定是否需要旋转来恢复平衡。
     *               如果需要旋转，它会选择合适的旋转方式来使树重新平衡。
     * @date: 2024/8/23 22:42
     */
    private TreeNode balance(TreeNode node) {

        return null;
    }
}
