/*
 * 83. Remove Duplicates from Sorted List (Easy)
 *
 * Equal values sit next to each other because the list is sorted. Walk through the list. If the next node has the same value as the current one, unlink the next node. Otherwise move forward. The first copy of each value stays.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == cur.val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }
}
