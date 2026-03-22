import java.util.List;

public class Node {
    int val;
    Node left;
    Node right;
    Node next;
    Node random;
    List<Node> children;

    Node() {
    }

    Node(int val) {
        this.val = val;
    }

    Node(int val, Node left, Node right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    Node(int val, List<Node> children) {
        this.val = val;
        this.children = children;
    }
}
