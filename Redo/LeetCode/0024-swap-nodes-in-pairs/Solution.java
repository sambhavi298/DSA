/*
 * 24. Swap Nodes in Pairs (Medium)
 *
 * With a dummy head and a `prev` pointer, rewire each pair (a, b) so prev -> b -> a -> rest, then move `prev` to `a` and repeat. Relinks nodes; no values are swapped.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head), prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode a = prev.next, b = a.next;
            a.next = b.next;
            b.next = a;
            prev.next = b;
            prev = a;
        }
        return dummy.next;
    }
}
