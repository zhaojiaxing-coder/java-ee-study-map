package Demo;

public class MySingleList implements IList {
    private ListNode head;

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }
    public ListNode cur; // 头节点

    public void createList(){
        ListNode node1 = new ListNode(12);
        ListNode node2 = new ListNode(23);
        ListNode node3 = new ListNode(34);
        ListNode node4 = new ListNode(45);
        ListNode node5 = new ListNode(56);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        this.cur = node1;
    }

    @Override
    public void addFirst(int data) {
//        头插法
        ListNode newNode = new ListNode(data);
        newNode.next = head;
        head = newNode;
    }

    @Override
    public void addLast(int data) {
        ListNode newNode = new ListNode(data);
        ListNode cur = this.head;
        if (cur == null){
//            检查空链表
            head = newNode;
            return;
        }
            //        先遍历链表 找到最后一个
            while(cur.next != null){
                cur = cur.next;
            }
//        找到最后一个节点  尾插数据
            cur.next = newNode;
    }

    @Override
    public void addIndex(int index, int data) {
        //任意位置插入,第一个数据节点为0号下标
        ListNode cur = this.head;
        if (index < 0 || index > size()){
            System.out.println("非法位置");
            return;
        } else if (index == 0) {
            addFirst(data);
            return;
        } else if (index == size()) {
            addLast(data);
            return;
        }else {
            for (int i = 0; i < index-1; i++) {
                cur = cur.next;
            }
            ListNode node = new ListNode(data);
            node.next = cur.next;
            cur.next = node;
        }
    }

    @Override
    public int size() {
        int count = 0;
        ListNode cur = this.head;
        while(cur != null){
            cur = cur.next;
            count++;
        }
        return count;
    }
    @Override
    public boolean contains(int key) {
        ListNode cur = this.head;
        while(cur != null){
            if (cur.val == key){
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    @Override
    public void remove(int key) {
//删除第一次出现关键字为key的节点

//        处理头节点是key
        if (head != null && head.val == key){
         head = head.next;
         return;
        }
        ListNode cur = head;
        while(cur != null && cur.next != null){
//            cur.next != null  防止空指针异常
            if (cur.next.val == key){
                cur.next = cur.next.next;
                return;
            }else {
                cur = cur.next;
            }
        }
    }

    @Override
    public void removeAllKey(int key) {
//        删除所有关键字为key的节点
        // 处理头节点是 key 的情况
        while (head != null && head.val == key) {
            head = head.next; // 重复删除头节点直到头节点不是 key
        }

        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == key) {
                cur.next = cur.next.next; // 删除所有匹配的节点
            } else {
                cur = cur.next; // 继续向后移动
            }
        }
    }

    @Override
    public void clear() {
        this.head = null;
    }

    @Override
    public void display() {
        ListNode cur = this.head;
        while(cur != null){
//            遍历链表 如果为 null说明遍历完成
            System.out.print(cur.val+" ");
            cur = cur.next;
        }
    }

//    反转链表
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            // 链表为空或者只有一个节点，直接返回
            return head;
        }
        ListNode newNode = null;  // 新链表的头节点初始化为 null
        while (head != null) {
            // 记录下一个节点，因为当前节点链接将被修改
            ListNode next = head.next;

            // 将当前节点插入到新头节点后面(头插法)
            head.next = newNode;    // 将当前节点的 next 指向新头节点
            newNode = head;         // 更新新头节点为当前节点

            // 移动到原始链表中的下一个节点
            head = next;
        }

        // 返回反转后的链表头节点
        return newNode;
    }
}

