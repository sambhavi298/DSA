/*
 * 86. Partition List (Medium)
 *
 * Build two separate chains while walking the list once. One chain collects nodes with value `< x`, the other collects the rest. Each chain keeps its original relative order. Then attach the "big" chain to the end of the "small" chain and cut the tail of the big chain, so the last node doesn't point back into the list and create a cycle.
 *
 * Time O(n), space O(1) because the existing nodes are relinked.
 */
class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode smallHead = new ListNode(0), bigHead = new ListNode(0);
        ListNode small = smallHead, big = bigHead;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (cur.val < x) { small.next = cur; small = cur; }
            else { big.next = cur; big = cur; }
        }
        big.next = null;
        small.next = bigHead.next;
        return smallHead.next;
    }
}
