import day02.H;
import day14.ListNode;

import java.util.PriorityQueue;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2026/3/21 17:43
 */
public class 链表 {
    /**
     * 92. 反转链表 II
     * 力扣链接：<a href="https://leetcode.cn/problems/reverse-linked-list-ii/">92. 反转链表 II</a>
     * 核心思路：先找到待反转区间前一个节点 pre，再用头插法把区间内节点逐个插到 pre 后面。
     * Tips：区间反转题优先考虑虚拟头结点 dummy，这样 left = 1 时也不用单独分类。
     */
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null){
            return head;
        }
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode pre = dummy;
        for(int i = 0; i < left-1; i++){
            pre = pre.next;
        }
        ListNode cur = pre.next;
        for (int i = 0; i < right - left; i++) {
            ListNode temp = cur.next;
            cur.next = temp.next;
            temp.next = pre.next;
            pre.next = temp;
        }
        return dummy.next;
    }

    /**
     * 21. 合并两个有序链表
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-two-sorted-lists/">21. 合并两个有序链表</a>
     * 核心思路：双指针同步推进，每次把较小节点接到结果链表尾部。
     * Tips：dummy + cur 是链表拼接题的通用模板，能显著减少头结点处理分支。
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null){
            return list1 == null ? list2 : list1;
        }
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (list1 != null && list2 != null){
            if (list1.val <= list2.val){
                cur.next = list1;
                list1 = list1.next;
            } else {
                cur.next = list2;
                list2 = list2.next;
            }
            cur = cur.next;
        }
        cur.next = list1 == null ? list2 : list1;

        return dummy.next;
    }

    /**
     * LCR 140. 训练计划 II
     * 力扣链接：<a href="https://leetcode.cn/problems/lian-biao-zhong-dao-shu-di-kge-jie-dian-lcof/">LCR 140. 训练计划 II</a>
     * 核心思路：快指针先走 cnt 步，再和慢指针一起走；快指针到尾时，慢指针正好指向倒数第 cnt 个节点。
     * Tips：这类“倒数第 k 个”题，本质就是固定双指针间距。
     */
    public ListNode trainingPlan(ListNode head, int cnt) {
        ListNode fast = head;
        ListNode slow = head;
        for (int i = 0; i < cnt; i++) {
            fast = fast.next;
        }
        while (fast != null){
            fast = fast.next;
            slow = slow.next;
        }
        return slow;
    }

    /**
     * 19. 删除链表的倒数第 N 个结点
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-nth-node-from-end-of-list/">19. 删除链表的倒数第 N 个结点</a>
     * 核心思路：让 fast 先走 n + 1 步，这样 slow 停下时恰好位于待删除节点的前一个位置。
     * Tips：删除链表节点时，如果需要操作前驱节点，优先引入 dummy。
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null){
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;

        return dummy.next;
    }

    /**
     * 83. 删除排序链表中的重复元素
     * 力扣链接：<a href="https://leetcode.cn/problems/remove-duplicates-from-sorted-list/">83. 删除排序链表中的重复元素</a>
     * 核心思路：排序链表中的重复值一定相邻，遍历时遇到相同值就直接跳过下一个节点。
     * Tips：先判断当前节点和 next 是否相同，这样可以原地去重，不需要额外空间。
     */
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null){
            return head;
        }
        ListNode cur = head;
        while (cur != null && cur.next != null){
            if (cur.val == cur.next.val){
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }

    /**
     * 141. 环形链表
     * 力扣链接：<a href="https://leetcode.cn/problems/linked-list-cycle/">141. 环形链表</a>
     * 核心思路：快慢指针同时出发，快指针每次走两步，慢指针每次走一步；有环就一定会相遇。
     * Tips：判环题先写 while (fast != null && fast.next != null)，避免空指针。
     */
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null){
            return false;
        }
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (slow == fast){
                return true;
            }
        }
        return false;
    }

    /**
     * 25. K 个一组翻转链表
     * 力扣链接：<a href="https://leetcode.cn/problems/reverse-nodes-in-k-group/">25. K 个一组翻转链表</a>
     * 核心思路：每次先判断剩余节点是否满 k 个，满足时再做局部反转，不足 k 个则原样保留。
     * Tips：这题通常拆成“找分组边界 + 反转区间 + 重新接回”三个步骤来写最稳。
     */
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode tail = head;
        for (int i = 0; i < k; i++) {
            if (tail == null){
                return head;
            }
            tail = tail.next;
        }

        ListNode newHead = reverK(head,tail);

        head.next = reverseKGroup(tail,k); // head变成当前链表的尾部

        return newHead;

    }

    private ListNode reverK(ListNode head, ListNode tail) {
        ListNode cur = head;
        ListNode pre = null;
        while (cur != tail){
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }
        return pre;
    }


    /**
     * 142. 环形链表 II
     * 力扣链接：<a href="https://leetcode.cn/problems/linked-list-cycle-ii/">142. 环形链表 II</a>
     * 核心思路：先用快慢指针判断是否有环；首次相遇后，一个指针回到头节点，再同步前进，相遇点就是入环点。
     * Tips：记住结论“头到入环点 = 相遇点到入环点”，这题就会非常顺。
     */
    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null){
            return head;
        }
        ListNode fast = head;
        ListNode slow = head;
        boolean flag = false;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                flag = true;
                break;
            }
        }
        if (!flag){
            return null;
        }
        slow = head;
        while (slow != fast){
            fast = fast.next;
            slow = slow.next;
        }

        return slow;
    }

    /**
     * 328. 奇偶链表
     * 力扣链接：<a href="https://leetcode.cn/problems/odd-even-linked-list/">328. 奇偶链表</a>
     * 核心思路：维护奇链和偶链两条子链，最后把奇链尾部接到偶链头部。
     * Tips：这里的奇偶指的是节点编号，不是节点值。
     */
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null){
            return head;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = head.next;

        while (even != null && even.next != null){
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead; // 奇数链尾 → 偶数链头

        return head;
    }

    /**
     * 143. 重排链表
     * 力扣链接：<a href="https://leetcode.cn/problems/reorder-list/">143. 重排链表</a>
     * 核心思路：先用快慢指针找中点，再反转后半段，最后把前后两段交叉合并。
     * Tips：这题是“找中点 + 反转链表 + 合并链表”三种基础操作的组合题，值得反复练。
     */
    public void reorderList(ListNode head) {
        // 边界处理：空链表/只有1个节点，无需重排
        if (head == null || head.next == null) {
            return;
        }
        ListNode fast = head;
        ListNode slow = head;
        while (fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode first = head;
        ListNode second = slow.next;
        slow.next = null; // 断开前后段（关键）

         second = reverseList(second);
         merge(first,second);
    }

    /**
     * 143. 重排链表的辅助方法：反转后半段链表。
     * 力扣链接：<a href="https://leetcode.cn/problems/reorder-list/">143. 重排链表</a>
     * 核心思路：标准迭代反转，pre 记录已反转部分，cur 继续向后推进。
     */
    private ListNode reverseList(ListNode head) {
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null){
            ListNode temp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = temp;
        }
        return pre;
    }

    /**
     * 143. 重排链表的辅助方法：交叉拼接前后两段链表。
     * 力扣链接：<a href="https://leetcode.cn/problems/reorder-list/">143. 重排链表</a>
     * 核心思路：每轮保存两边的下一节点，再完成 l1 -> l2 -> 原 l1.next 的连接。
     * Tips：链表重连前先存临时指针，否则很容易把后续节点丢掉。
     */
    private void merge(ListNode l1, ListNode l2) {
        while (l1 != null && l2 != null){
            ListNode temp1 = l1.next;
            ListNode temp2 = l2.next;
            l1.next = l2;
            l1 = temp1;
            l2.next = l1;
            l2 = temp2;
        }
    }

    /**
     * 23. 合并 K 个升序链表
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-k-sorted-lists/">23. 合并 K 个升序链表</a>
     * 核心思路：分治地把区间拆成左右两半，递归合并后再把两个有序链表归并。
     * Tips：把 k 路合并降成多次两两合并，复杂度能从朴素解法优化到 O(N log k)。
     */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0){
            return null;
        }
        return mergeK(lists,0,lists.length-1);
    }

    /**
     * 23. 合并 K 个升序链表的分治递归。
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-k-sorted-lists/">23. 合并 K 个升序链表</a>
     * 核心思路：不断二分区间，直到区间里只剩一条链表。
     */
    private ListNode mergeK(ListNode[] lists, int left, int right) {
        if (left == right){
            return lists[left];
        }
        int mid = left + (right - left)/2;
        ListNode l1 = mergeK(lists,left,mid);
        ListNode l2 = mergeK(lists,mid+1,right);
       return mergeTwo(l1,l2);
    }

    /**
     * 23. 合并 K 个升序链表的基础操作：合并两条有序链表。
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-k-sorted-lists/">23. 合并 K 个升序链表</a>
     * 核心思路：这是归并排序里的 merge 过程，也是分治解法的核心子问题。
     */
    private ListNode mergeTwo(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (l1 != null && l2 != null){
            if (l1.val <= l2.val){
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        cur.next = l1 == null ? l2 : l1;
        return dummy.next;
    }

    /**
     * 23. 合并 K 个升序链表
     * 力扣链接：<a href="https://leetcode.cn/problems/merge-k-sorted-lists/">23. 合并 K 个升序链表</a>
     * 核心思路：用最小堆维护当前每条链表的头节点，每次弹出最小节点并补入它的下一个节点。
     * Tips：优先队列解法同样是 O(N log k)，写法更直观，适合先掌握。
     */
    public ListNode mergeKListspq(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
       PriorityQueue<ListNode> pq = new PriorityQueue<>(((a,b )-> a.val- b.val));
        for (ListNode node : lists){
            if (node != null){
                pq.offer(node);
            }
        }
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (!pq.isEmpty()){
            ListNode node = pq.poll();
            cur.next = node;
            cur = cur.next;
            if (node.next != null){
                pq.offer(node.next);
            }
        }
        return dummy.next;
    }



}
