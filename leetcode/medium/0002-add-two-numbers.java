/*
 * LeetCode 2. Add Two Numbers  (Medium)
 * https://leetcode.com/problems/add-two-numbers/
 *
 * Idea: Digit-by-digit addition with a carry, building the result list as you go.
 * Time: O(max(n,m))   Space: O(max(n,m))
 */

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), cur = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int s = carry + (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0);
            carry = s / 10;
            cur.next = new ListNode(s % 10);
            cur = cur.next;
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        return dummy.next;
    }
}
