package Demo4;

public class CircularQueue {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node tail;  // 仅使用一个指针指向队尾

    // 构造函数，初始化循环链表（带头结点）
    public CircularQueue() {
        tail = new Node(-1);  // 使用 -1 作为头结点的哑值
        tail.next = tail;     // 初始化为循环链表，指向自身
    }

    // 检查队列是否为空
    public boolean isEmpty() {
        return tail.next == tail;
    }

    // 入队操作
    public void enqueue(int data) {
        Node newNode = new Node(data);
        newNode.next = tail.next.next;   // 新节点指向头结点的下一个节点
        tail.next.next = newNode;        // 头结点指向新的节点
        tail = newNode;                  // 更新尾指针指向新的节点
    }

    // 出队操作
    public Integer dequeue() {
        if (isEmpty()) {  // 如果队列为空，返回null
            System.out.println("队列为空！");
            return null;
        }

        Node head = tail.next;       // 获取头结点
        Node first = head.next;      // 获取第一个有效节点
        head.next = first.next;      // 头结点的 next 指向第二个有效节点

        // 如果队列中只有一个元素，出队后更新尾指针指向头结点
        if (tail == first) {
            tail = head;
        }

        return first.data;           // 返回第一个节点的数据
    }

    // 打印队列内容
    public void printQueue() {
        if (isEmpty()) {  // 如果队列为空，则输出提示信息
            System.out.println("队列为空！");
            return;
        }

        Node current = tail.next.next;  // 跳过头结点，从第一个有效节点开始遍历
        while (current != tail.next) {  // 遍历直到回到头结点
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();  // 换行
    }

    // 测试用例
    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue();

        // 入队操作
        System.out.println("入队 1, 2, 3");
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.printQueue();  // 应该输出 1 2 3

        // 出队操作
        System.out.println("出队一个元素");
        int dequeuedValue = queue.dequeue();
        System.out.println("出队的值: " + dequeuedValue);  // 应该输出 1
        queue.printQueue();  // 应该输出 2 3

        // 再次出队操作
        System.out.println("出队两个元素");
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 2
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 3
        queue.printQueue();  // 应该输出 "队列为空！"

        // 尝试从空队列出队
        System.out.println("尝试从空队列出队");
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 null, 并提示队列为空

        // 再次入队操作
        System.out.println("入队 4, 5");
        queue.enqueue(4);
        queue.enqueue(5);
        queue.printQueue();  // 应该输出 4 5
    }
}
