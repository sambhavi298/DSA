/*
 * 25. Reverse Nodes in k-Group (Hard)
 *
 * For each group, first check that k nodes exist. If so, reverse them in place by pointing the first node at what follows the group, then reconnect the previous group's tail to the new group head. Leftover nodes (fewer than k) stay untouched.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head), groupPrev = dummy;
        while (true) {
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) kth = kth.next;
            if (kth == null) break;               // fewer than k nodes left
            ListNode groupNext = kth.next;
            ListNode prev = groupNext, cur = groupPrev.next;
            while (cur != groupNext) {            // reverse the k nodes
                ListNode nxt = cur.next;
                cur.next = prev;
                prev = cur;
                cur = nxt;
            }
            ListNode newTail = groupPrev.next;    // old first node is now the tail
            groupPrev.next = kth;
            groupPrev = newTail;
        }
        return dummy.next;
    }
}
