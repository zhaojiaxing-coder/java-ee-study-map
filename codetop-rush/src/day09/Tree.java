package day09;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 * @author ZJX
 * @version 1.0
 * @descption 二叉树
 * @since 2025/10/12 20:23
 */
public class Tree {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean IsBalanced_Solution(TreeNode root) {
        if (root == null) {
            return true;
        }
        int left = getHeight(root.left);
        int right = getHeight(root.right);
        if (Math.abs(left - right) > 1) {
            return false;
        }
        return IsBalanced_Solution(root.left) && IsBalanced_Solution(root.right);
    }

    private int getHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }

        return Math.max(getHeight(node.left), getHeight(node.right)) + 1;
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> levelRet = new LinkedList<>();
            for (int i = 0; i < size; i++) {
                TreeNode poll = queue.poll();
                levelRet.add(poll.val);
                if (poll.left != null) {
                    queue.offer(poll.left);
                }
                if (poll.right != null) {
                    queue.offer(poll.right);
                }
            }
            ret.add(levelRet);
        }
        return ret;
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean flag = true;
        while (!queue.isEmpty()) {
            List<Integer> level = new LinkedList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (flag) {
                    level.add(node.val);
                } else {
                    level.add(0, node.val);
                }
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            flag = !flag;
            ret.add(level);
        }
        return ret;
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (i == size - 1) {
                    ret.add(node.val);
                }
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
        }
        return ret;
    }

    public List<Integer> rightSideViewDFS(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        dfsRight(root, 0, ret);
        return ret;
    }

    private void dfsRight(TreeNode root, int depth, List<Integer> ret) {
        if (root == null) return;
        if (depth == ret.size()) {
            ret.add(root.val);
        }
        dfsRight(root.right, depth + 1, ret);
        dfsRight(root.left, depth + 1, ret);
    }


    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            TreeNode node = stack.pop();
            ret.add(node.val);
            cur = node.right;
        }
        return ret;
    }

    private void dfsIn(TreeNode node, List<Integer> ret) {
        if (node == null) return;
        dfsIn(node.left, ret);
        ret.add(node.val);
        dfsIn(node.right, ret);
    }


    public List<Integer> preorderTraversalDFS(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        dfsPre(root, ret);
        return ret;
    }

    private void dfsPre(TreeNode root, List<Integer> ret) {
        if (root == null) return;
        ret.add(root.val);
        dfsPre(root.left, ret);
        dfsPre(root.right, ret);
    }

    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            ret.add(node.val);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return ret;
    }

    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return checkTree(root.left, root.right);
    }

    private boolean checkTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return checkTree(p.left, q.right) && checkTree(p.right, q.left);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return isSameTree(p.right, q.right) && isSameTree(p.left, q.left);
    }

    public List<Integer> postorderTraversalDFS(TreeNode root) {
        List<Integer> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        dfsPost(root, ret);
        return ret;
    }

    private void dfsPost(TreeNode node, List<Integer> ret) {
        if (node == null) {
            return;
        }
        dfsPost(node.left, ret);
        dfsPost(node.right, ret);
        ret.add(node.val);
    }

    public List<List<Integer>> levelOrderDFS(TreeNode root) {
        List<List<Integer>> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        dfslevelOrderDFS(root, 0, ret);
        return ret;
    }

    private void dfslevelOrderDFS(TreeNode node, int level, List<List<Integer>> ret) {
        if (node == null) {
            return;
        }
        if (level == ret.size()) {
            ret.add(new LinkedList<>());
        }
        ret.get(level).add(node.val);
        dfslevelOrderDFS(node.left, level + 1, ret);
        dfslevelOrderDFS(node.right, level + 1, ret);
    }

    public List<List<Integer>> zigzagLevelOrderDFS(TreeNode root) {
        List<List<Integer>> ret = new LinkedList<>();
        if (root == null) {
            return ret;
        }
        dfszigzagLevelOrderDFS(root, 0, ret);
        return ret;
    }

    private void dfszigzagLevelOrderDFS(TreeNode node, int level, List<List<Integer>> ret) {
        if (node == null) {
            return;
        }
        if (level == ret.size()) {
            ret.add(new LinkedList<>());
        }
        List<Integer> list = ret.get(level);
        if (level % 2 == 0) {
            list.add(node.val);
        } else {
            list.add(0, node.val);
        }
        dfszigzagLevelOrderDFS(node.left, level + 1, ret);
        dfszigzagLevelOrderDFS(node.right, level + 1, ret);
    }

    public boolean isValidBSTDFS(TreeNode root) {
        if (root == null) {
            return true;
        }

        // 初始上下界用long类型的极值，避免int边界值冲突
        return dfsIsValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean dfsIsValidBST(TreeNode node, long minValue, long maxValue) {
        if (node == null) {
            return true;
        }
        int value = node.val;
        if (value <= minValue || value >= maxValue) {
            return false;
        }

        return dfsIsValidBST(node.left, minValue, value) && dfsIsValidBST(node.right, value, maxValue);
    }

    public boolean isValidBST(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        long preVal = Long.MIN_VALUE;
        while (!stack.isEmpty() || root != null) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            TreeNode node = stack.pop();
            if (node.val <= preVal) {
                return false;
            }
            preVal = node.val;
            root = node.right;
        }
        return true;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (root.val > p.val && root.val > q.val) {
                root = root.left;
            } else if (root.val < p.val && root.val < q.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }

    public boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }
        int left = getHeight(root.left);
        int right = getHeight(root.right);
        if (Math.abs(left - right) > 1) {
            return false;
        }
        return isBalanced(root.left) && isBalanced(root.right);
    }

    int max;

    public int diameterOfBinaryTree(TreeNode root) {
        getDepth(root);
        return max;
    }

    private int getDepth(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = getDepth(node.left);
        int right = getDepth(node.right);
        max = Math.max(max, left + right);
        return Math.max(left, right) + 1;
    }

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }

    private int maxGain(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(maxGain(node.left), 0);
        int right = Math.max(maxGain(node.right), 0);
        int cur = node.val + left + right;
        maxSum = Math.max(cur, maxSum);
        return node.val + Math.max(left, right);
    }

}

