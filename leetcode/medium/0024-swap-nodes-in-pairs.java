/*
 * LeetCode 24. Swap Nodes in Pairs  (Medium)
 * https://leetcode.com/problems/swap-nodes-in-pairs/
 *
 * Idea: Dummy head plus three pointers to rewire each pair in place.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode a = prev.next, b = a.next;
            a.next = b.next; b.next = a; prev.next = b;
            prev = a;
        }
        return dummy.next;
    }
}
