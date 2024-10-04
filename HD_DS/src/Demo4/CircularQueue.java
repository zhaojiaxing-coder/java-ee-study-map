package Demo4;

//     这个再研究一下
public class CircularQueue {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node tail;  // 指向队尾节点

    // 构造函数，初始化带头节点的循环链表队列
    public CircularQueue() {
        tail = new Node(-1);  // 头节点，哑节点
        tail.next = tail;     // 初始化时，头节点的 next 指向自身，形成一个空的循环链表
    }

    // 检查队列是否为空
    public boolean isEmpty() {
        return tail.next == tail;  // 如果 tail.next == tail 说明队列为空
    }

    // 置队空操作
    public void clear() {
        tail.next = tail;  // 将头节点的 next 指向自身，即将队列重置为空
    }

    // 入队操作
    public void enqueue(int data) {
        Node newNode = new Node(data);   // 创建新节点
        if (isEmpty()) {
            // 如果队列为空，新节点成为队列的第一个有效节点
            tail.next = newNode;
            newNode.next = tail;  // 新节点的 next 指向尾节点
        } else {
            // 否则，新节点插入到尾节点后面
            newNode.next = tail.next;
            tail.next = newNode;  // 尾节点的 next 指向新节点
        }
        tail = newNode;  // 更新尾指针指向新的节点
    }

    // 出队操作
    public Integer dequeue() {
        if (isEmpty()) {
            System.out.println("队列为空，无法出队！");
            return null;  // 如果队列为空，返回 null
        }

        Node head = tail.next;   // 头节点
        Node first = head.next;  // 第一个有效节点

        // 将头节点的 next 指向第二个有效节点
        head.next = first.next;

        // 如果出队后队列为空，更新尾指针指向头节点
        if (first == tail) {
            tail = head;
        }

        return first.data;  // 返回出队节点的数据
    }

    // 打印队列内容
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("队列为空！");
            return;
        }

        Node current = tail.next.next;  // 从第一个有效节点开始遍历
        while (current != tail.next) {  // 循环直到回到头节点
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // 测试用例
    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue();

        // 测试入队操作
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.printQueue();  // 应该输出 1 2 3

        // 测试出队操作
        int dequeuedValue = queue.dequeue();
        System.out.println("出队的值: " + dequeuedValue);  // 应该输出 1
        queue.printQueue();  // 应该输出 2 3

        // 再次测试出队操作
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 2
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 3
        queue.printQueue();  // 应该输出 "队列为空！"

        // 测试从空队列出队
        System.out.println("出队的值: " + queue.dequeue());  // 应该输出 null, 并提示队列为空

        // 再次入队操作
        queue.enqueue(4);
        queue.enqueue(5);
        queue.printQueue();  // 应该输出 4 5

        // 测试清空队列
        System.out.println("清空队列");
        queue.clear();
        queue.printQueue();  // 应该输出 "队列为空！"

        // 清空后再次入队测试
        queue.enqueue(6);
        queue.printQueue();  // 应该输出 6
    }
}
