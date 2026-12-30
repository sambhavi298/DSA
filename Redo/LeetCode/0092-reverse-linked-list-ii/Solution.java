/*
 * 92. Reverse Linked List II (Medium)
 *
 * Walk to the node just before position `left` (a dummy head handles `left = 1`). Then repeat `right - left` times: take the node after the current segment's first node and move it to the front of the segment. Each move reverses one more link, and the segment ends up reversed in place in a single pass.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        for (int i = 1; i < left; i++) pre = pre.next;
        ListNode cur = pre.next; // stays the tail of the reversed part
        for (int i = 0; i < right - left; i++) {
            ListNode nxt = cur.next;
            cur.next = nxt.next;
            nxt.next = pre.next;
            pre.next = nxt;
        }
        return dummy.next;
    }
}
