package Demo;

public class MyQueue {
//    使用双向链表实现队列
//    先进先出
    static class ListNode{
        private int val;
        private ListNode prior;
        private ListNode next;

        public ListNode(int val){
            this.val = val;
        }
    }

    private ListNode front;// 队头
    private ListNode rear;// 队尾
    private int usedSize;

    // 添加元素到队列的尾部
    public boolean offer(int x) {
        ListNode node = new ListNode(x);
        if (rear == null) {
            // 队列为空时，初始化头和尾
            front = node;
            rear = node;
        } else {
            // 队列非空，插入到尾部
            rear.next = node;
            node.prior = rear;
            rear = node;
        }
        return true;  // 插入成功返回 true
    }

    // 从队列的头部移除元素
    public Integer poll() {
        if (front == null) {
            // 队列为空
            return null;
        }
        int value = front.val;
        front = front.next;
        if (front == null) {
            // 队列变空，更新rear
            rear = null;
        } else {
            front.prior = null;
        }
        return value;
    }

    public int peek(){
        return front.val;
    }

    public int size(){
        return usedSize;
    }

    public boolean isEmpty(){
        return usedSize == 0;
    }
}
