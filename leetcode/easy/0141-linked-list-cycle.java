/*
 * LeetCode 141. Linked List Cycle  (Easy)
 * https://leetcode.com/problems/linked-list-cycle/
 *
 * Idea: Floyd's tortoise and hare: if the pointers ever meet there is a cycle.
 * Time: O(n)   Space: O(1)
 */

public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
