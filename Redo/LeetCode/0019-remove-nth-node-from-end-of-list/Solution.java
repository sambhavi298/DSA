/*
 * 19. Remove Nth Node From End of List (Medium)
 *
 * Two pointers with a gap: advance the fast pointer n+1 steps from a dummy head, then move both until fast falls off the end. The slow pointer now sits just before the node to delete.
 *
 * Time O(L) for list length L, space O(1).
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
