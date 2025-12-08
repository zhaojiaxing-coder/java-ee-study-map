package bit;

import day14.ListNode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.PriorityQueue;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/12/8 09:59
 */
public class Day37 {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }
        return (goal + goal).contains(s);
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        PriorityQueue<ListNode> priorityQueue = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null) {
                priorityQueue.offer(node);
            }
        }
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        while (!priorityQueue.isEmpty()) {
            ListNode node = priorityQueue.poll();
            cur.next = node;
            cur = cur.next;
            if (node.next != null) {
                priorityQueue.offer(node.next);
            }
        }
        return dummy.next;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        String s1 = in.readLine();
        StringBuilder s = new StringBuilder(s1).reverse();
        boolean[] used = new boolean[10];
        StringBuilder ret = new StringBuilder();
        for (char ch : s.toString().toCharArray()) {
            int num = ch - '0';
            if (!used[num]) {
                ret.append(ch);
                used[num] = true;
            }
        }
        out.println(ret);
        out.close();
    }

}

