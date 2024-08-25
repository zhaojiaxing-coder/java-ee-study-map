package tree;

//   二叉搜索树 → AVL树（高度平衡的二叉搜索树） → 红黑树（通过减少旋转操作来优化平衡）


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
                balance(cur);
                break;  // 调整之后直接退出循环，不再向上回溯   只需调整最近的失衡结点就可解决全部祖先失衡问题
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

//    AVL树的平衡调整主要依赖于四种旋转操作：左旋、右旋、左-右旋和右-左旋
//        思路:  根据冲突结点的平衡因子判断要用哪种旋转操作
    private TreeNode balance(TreeNode node) {
        if (node.balanceFactor == -2) {
            // 左子树过高，使用右旋或左右旋
            if (node.left.balanceFactor <= 0) { // -1
                // 左子树高，使用右旋
                return rightRotate(node);
            } else {
                // 左子树高，使用左右旋
                return leftRightRotate(node); // 1
            }
        } else if (node.balanceFactor == 2) {
            // 右子树过高，使用左旋或右左旋
            if (node.right.balanceFactor >= 0) { // 1
                // 右子树高，使用左旋
                return leftRotate(node);
            } else {
                // 右子树高，使用右左旋
                return rightLeftRotate(node); // -1
            }
        }
        return node;
    }


    private TreeNode leftRotate(TreeNode parent) {
        TreeNode subR = parent.right;  // 右子节点
        TreeNode subRL = subR.left;    // 右子节点的左子节点

        subR.left = parent;            // 旋转：父节点变为左子节点
        parent.right = subRL;          // 调整：原左子节点接到右侧

        return subR;                   // 返回新的根节点
    }

    private TreeNode rightRotate(TreeNode parent) {
        TreeNode subL = parent.left;   // 左子节点
        TreeNode subLR = subL.right;   // 左子节点的右子节点

        subL.right = parent;           // 旋转：父节点变为右子节点
        parent.left = subLR;           // 调整：原右子节点接到左侧

        return subL;                   // 返回新的根节点
    }

    private TreeNode leftRightRotate(TreeNode parent) {
        parent.left = leftRotate(parent.left); // 先对左子节点进行左旋
        return rightRotate(parent);            // 然后对父节点进行右旋
    }

    private TreeNode rightLeftRotate(TreeNode parent) {
        parent.right = rightRotate(parent.right); // 先对右子节点进行右旋
        return leftRotate(parent);                // 然后对父节点进行左旋
    }

//    判断是否为AVL树
    public Boolean isAVLTree(TreeNode root){
//        1. 判断是否为二叉搜索树(BST)
//        2. 判断其是否平衡
        return isBST(root,null,null) && isBalanced(root);
    }

    private Boolean isBST(TreeNode node, Integer min, Integer max) {
        if (node == null){
            return true; // 空节点自然是BST
        }

        // 如果当前节点值不在允许的范围内，返回false
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }

        // 递归检查左子树，左子树节点值的最大值应该小于当前节点值
        // 递归检查右子树，右子树节点值的最小值应该大于当前节点值
        return isBST(node.left, min, node.val) && isBST(node.right, node.val, max);
    }

    private boolean isBalanced(TreeNode root) {
        if (root == null){
            return true;
        }
//        思路: 计算出 左右子树的高度 看是否满足平衡二叉树的条件
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        return Math.abs(leftHeight - rightHeight) <= 1
                && isBalanced(root.left) && isBalanced(root.right);
    }

    private int getHeight(TreeNode root){
//        二叉树的高度 = 左右子树高度的较大值 + 1(根节点)
        if (root == null){
            return 0;
        }

        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);
        return leftHeight > rightHeight ? (leftHeight+1) :(rightHeight+1) ;
    }
}
