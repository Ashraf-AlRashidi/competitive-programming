/*
 * LeetCode 206. Reverse Linked List  (Easy)
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * Idea: Walk the list once, re-pointing each node to its predecessor.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
