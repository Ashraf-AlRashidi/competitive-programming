/*
 * LeetCode 23. Merge k Sorted Lists  (Hard)
 * https://leetcode.com/problems/merge-k-sorted-lists/
 *
 * Idea: Keep the current head of every list in a min-heap and always take the smallest.
 * Time: O(N log k)   Space: O(k)
 */

import java.util.*;
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((x, y) -> x.val - y.val);
        for (ListNode n : lists) if (n != null) pq.add(n);
        ListNode dummy = new ListNode(0), cur = dummy;
        while (!pq.isEmpty()) {
            ListNode n = pq.poll();
            cur.next = n; cur = n;
            if (n.next != null) pq.add(n.next);
        }
        return dummy.next;
    }
}
