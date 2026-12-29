/*
 * 82. Remove Duplicates from Sorted List II (Medium)
 *
 * Any value that appears more than once must disappear completely, including its first copy. Put a dummy node before the head so the head can be removed too. Keep `prev` as the last node known to be kept. If `cur` starts a run of equal values, skip the whole run and link `prev` past it. Otherwise `cur` is unique, so advance `prev` to it.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy, cur = head;
        while (cur != null) {
            if (cur.next != null && cur.next.val == cur.val) {
                int v = cur.val;
                while (cur != null && cur.val == v) cur = cur.next;
                prev.next = cur;
            } else {
                prev = cur;
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}
