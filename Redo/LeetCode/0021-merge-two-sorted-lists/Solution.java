/*
 * 21. Merge Two Sorted Lists (Easy)
 *
 * Walk both lists with a dummy head, always linking the smaller current node to the tail; when one list runs out, attach the rest of the other.
 *
 * Time O(m + n), space O(1).
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) { tail.next = list1; list1 = list1.next; }
            else { tail.next = list2; list2 = list2.next; }
            tail = tail.next;
        }
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }
}
