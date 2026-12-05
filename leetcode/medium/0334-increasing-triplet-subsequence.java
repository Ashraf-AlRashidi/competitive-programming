/*
 * LeetCode 334. Increasing Triplet Subsequence  (Medium)
 * https://leetcode.com/problems/increasing-triplet-subsequence/
 *
 * Idea: Keep the smallest first and second values seen; a later larger value completes the triplet.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean increasingTriplet(int[] nums) {
        int a = Integer.MAX_VALUE, b = Integer.MAX_VALUE;
        for (int x : nums) {
            if (x <= a) a = x;
            else if (x <= b) b = x;
            else return true;
        }
        return false;
    }
}
