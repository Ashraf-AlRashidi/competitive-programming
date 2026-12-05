/*
 * LeetCode 239. Sliding Window Maximum  (Hard)
 * https://leetcode.com/problems/sliding-window-maximum/
 *
 * Idea: Deque of indices with decreasing values; drop indices that leave the window and values smaller than the incoming one.
 * Time: O(n)   Space: O(k)
 */

import java.util.*;
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) dq.pollLast();
            dq.addLast(i);
            if (i >= k - 1) res[i - k + 1] = nums[dq.peekFirst()];
        }
        return res;
    }
}
