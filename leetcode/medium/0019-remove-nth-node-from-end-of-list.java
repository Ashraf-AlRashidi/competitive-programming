/*
 * LeetCode 19. Remove Nth Node From End of List  (Medium)
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * Idea: Advance a fast pointer n+1 steps, then move both until fast ends; slow is just before the node to drop.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next;
        while (fast != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
