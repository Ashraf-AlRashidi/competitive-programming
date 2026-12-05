/*
 * LeetCode 367. Valid Perfect Square  (Easy)
 * https://leetcode.com/problems/valid-perfect-square/
 *
 * Idea: Binary search for an integer whose square equals num, using long to avoid overflow.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean isPerfectSquare(int num) {
        long lo = 1, hi = num;
        while (lo <= hi) {
            long mid = (lo + hi) / 2, sq = mid * mid;
            if (sq == num) return true;
            if (sq < num) lo = mid + 1; else hi = mid - 1;
        }
        return false;
    }
}
