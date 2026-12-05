/*
 * LeetCode 209. Minimum Size Subarray Sum  (Medium)
 * https://leetcode.com/problems/minimum-size-subarray-sum/
 *
 * Idea: Sliding window: grow right, and shrink from the left while the sum still reaches the target.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int best = Integer.MAX_VALUE, sum = 0, l = 0;
        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];
            while (sum >= target) { best = Math.min(best, r - l + 1); sum -= nums[l++]; }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
