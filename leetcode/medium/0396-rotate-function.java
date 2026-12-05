/*
 * LeetCode 396. Rotate Function  (Medium)
 * https://leetcode.com/problems/rotate-function/
 *
 * Idea: From F(k) to F(k+1) every element gains the total sum except the last one, which loses n times its value.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length; long sum = 0, f = 0;
        for (int i = 0; i < n; i++) { sum += nums[i]; f += (long) i * nums[i]; }
        long best = f;
        for (int k = 1; k < n; k++) {
            f = f + sum - (long) n * nums[n - k];
            best = Math.max(best, f);
        }
        return (int) best;
    }
}
