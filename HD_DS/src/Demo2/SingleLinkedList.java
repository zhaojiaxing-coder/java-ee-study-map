package Demo2;

public class SingleLinkedList {
    private ListNode head;// 头结点

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }

    }

//  任意位置插入节点
    public void insert(int x){
        ListNode newNode = new ListNode(x);
//        链表为空 或 新节点值小于头节点的值,直接插入到头部
        if (head == null || head.val >= x){
            newNode.next = head;
            head = newNode;
            return;
        }

//      遍历链表 找到要插入的位置
        ListNode cur = head;
        while(cur.next != null && cur.next.val < x){
            cur = cur.next;
        }
//        插入新节点
        newNode.next = cur.next;
        cur.next = newNode;
    }

    //        设计一算法，逆置带头结点的动态链表 L
    public ListNode reverseList(){
        ListNode pre = null;//准备逆序的头结点
        ListNode cur = head;
        while(cur != null){
           ListNode temp = cur.next;
           cur.next = pre;
          pre = cur;
          cur = temp;
        }
        head = pre; // 更新头结点为新的头结点
        return pre; // 返回新的头结点
    }

    /**
     * 将两个递增有序链表合并为一个递减有序链表     使用 归并排序算法
     * @param listA 链表A
     * @param listB 链表B
     * @return 返回新链表C的头节点，链表C递减有序
     */
    public static SingleLinkedList mergeDescending(SingleLinkedList listA, SingleLinkedList listB) {
        ListNode a = listA.head;
        ListNode b = listB.head;
        ListNode headC = null; // 新链表C的头节点，初始为空

        while (a != null && b != null) {
            if (a.val <= b.val) {
                // A的当前节点值较小或等于B的当前节点值
                ListNode nextA = a.next; // 保存A的下一个节点
                a.next = headC;         // 将A的当前节点插入到C的头部
                headC = a;              // 更新C的头节点
                a = nextA;              // A移动到下一个节点
            } else {
                // B的当前节点值较小
                ListNode nextB = b.next; // 保存B的下一个节点
                b.next = headC;         // 将B的当前节点插入到C的头部
                headC = b;              // 更新C的头节点
                b = nextB;              // B移动到下一个节点
            }
        }

        // 处理任何剩余的A链表节点
        while (a != null) {
            ListNode nextA = a.next; // 保存A的下一个节点
            a.next = headC;          // 插入A的当前节点到C的头部
            headC = a;               // 更新C的头节点
            a = nextA;               // A移动到下一个节点
        }

        // 处理任何剩余的B链表节点
        while (b != null) {
            ListNode nextB = b.next; // 保存B的下一个节点
            b.next = headC;          // 插入B的当前节点到C的头部
            headC = b;               // 更新C的头节点
            b = nextB;               // B移动到下一个节点
        }

        SingleLinkedList result = new SingleLinkedList();
        result.head = headC; // 将合并后的链表头节点设置为新链表的头节点
        return result;
    }

//    打印链表
    public void printList(){
        ListNode cur = head;
        while(cur != null){
            System.out.print(cur.val+"  ");
            cur = cur.next;
        }
        System.out.println();
    }

}
