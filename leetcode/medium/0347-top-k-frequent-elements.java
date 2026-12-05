/*
 * LeetCode 347. Top K Frequent Elements  (Medium)
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Idea: Count frequencies, then keep a min-heap of the k most frequent values.
 * Time: O(n log k)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) cnt.merge(x, 1, Integer::sum);
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> cnt.get(a) - cnt.get(b));
        for (int x : cnt.keySet()) { pq.add(x); if (pq.size() > k) pq.poll(); }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) res[i] = pq.poll();
        return res;
    }
}
