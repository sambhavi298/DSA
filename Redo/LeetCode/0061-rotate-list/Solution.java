/*
 * 61. Rotate List (Medium)
 *
 * Rotating right by k means the last k nodes become the front. Walk to the tail while counting the length n, reduce k modulo n, then find the node that will become the new tail (the one at position n-k-1), cut the list there, and link the old tail to the old head.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) { tail = tail.next; n++; }
        k %= n;
        if (k == 0) return head;
        ListNode newTail = head;
        for (int i = 0; i < n - k - 1; i++) newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        return newHead;
    }
}
