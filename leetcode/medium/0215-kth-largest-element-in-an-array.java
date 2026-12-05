/*
 * LeetCode 215. Kth Largest Element in an Array  (Medium)
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Idea: Keep a min-heap of size k; its root is the k-th largest.
 * Time: O(n log k)   Space: O(k)
 */

import java.util.*;
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) { pq.add(x); if (pq.size() > k) pq.poll(); }
        return pq.peek();
    }
}
