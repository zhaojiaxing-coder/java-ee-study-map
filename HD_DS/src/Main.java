import java.util.Scanner;

// 注意类名必须为 Main, 不要有任何 package xxx 信息
public class Main {
    static class TreeNode {
        private char val;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(char val) {
            this.val = val;
        }

    }

    public static int index; //全局索引

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String str = in.nextLine();
            TreeNode tree = createTree(str);
            inOrder(tree);
        }
    }

    public static TreeNode createTree(String str) {
        if (index >= str.length()){
            return null;
        }
        char cur = str.charAt(index);
        index++;
        if (cur == '#'){
            return null;
        }
        TreeNode node = new TreeNode(cur);

        node.left = createTree(str);
        node.right = createTree(str);
        return node;
    }

    public static void inOrder(TreeNode root) {
//        中序遍历  左 根 右
        if(root == null){
            return;
        }

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

}