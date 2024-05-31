package Demo3;

class Node {
    char data;
    Node next;

    public Node(char data) {
        this.data = data;
        this.next = null;
    }
}
public class SplitList {
    Node alphaHead, numHead, otherHead; // 三个循环链表的头节点

    public SplitList() {
//        创建三个循环链表 存放三种数据
        alphaHead = new Node('\0');
        numHead = new Node('\0');
        otherHead = new Node('\0');
        alphaHead.next = alphaHead;
        numHead.next = numHead;
        otherHead.next = otherHead;
    }

    public void splitList(Node head) {
        Node alphaTail = alphaHead, numTail = numHead, otherTail = otherHead;

        Node current = head;
        while (current != null) {
            Node next = current.next;
            if (Character.isDigit(current.data)) { // 数字
                numTail.next = current;
                numTail = current;
                numTail.next = numHead; // 保持循环
            } else if (Character.isLetter(current.data)) { // 字母
                alphaTail.next = current;
                alphaTail = current;
                alphaTail.next = alphaHead; // 保持循环
            } else { // 其他字符
                otherTail.next = current;
                otherTail = current;
                otherTail.next = otherHead; // 保持循环
            }
            current = next;
        }
    }

    public void printList(Node head) {
        Node current = head.next;
        if (current != head) {
            do {
                System.out.print(current.data + " -> ");
                current = current.next;
            } while (current != head);
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        SplitList list = new SplitList();
        Node head = new Node('1');
        head.next = new Node('c');
        head.next.next = new Node('!');
        head.next.next.next = new Node('h');
        head.next.next.next.next = new Node('$');
        head.next.next.next.next.next = new Node('2');
        head.next.next.next.next.next.next = new Node('3');
        head.next.next.next.next.next.next.next = new Node('i');
        head.next.next.next.next.next.next.next.next = new Node('n');
        head.next.next.next.next.next.next.next.next.next = new Node('#');
        head.next.next.next.next.next.next.next.next.next.next = new Node('a');

        list.splitList(head);
        System.out.println("字母链表 :");
        list.printList(list.alphaHead);
        System.out.println("数字链表 :");
        list.printList(list.numHead);
        System.out.println("其他字符链表 :");
        list.printList(list.otherHead);
    }
}
