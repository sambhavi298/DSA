import java.util.*;

/*
 * 23. Merge k Sorted Lists (Hard)
 *
 * Keep a min-heap holding the current head of each list. Repeatedly pop the smallest, append it to the result, and push that node's successor.
 *
 * Time O(N log k) for N total nodes, space O(k).
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode node : lists) if (node != null) pq.offer(node);
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!pq.isEmpty()) {
            ListNode cur = pq.poll();
            tail.next = cur;
            tail = cur;
            if (cur.next != null) pq.offer(cur.next);
        }
        return dummy.next;
    }
}
