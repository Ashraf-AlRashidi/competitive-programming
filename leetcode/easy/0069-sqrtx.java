/*
 * LeetCode 69. Sqrt(x)  (Easy)
 * https://leetcode.com/problems/sqrtx/
 *
 * Idea: Binary search the answer in [1, x/2] and return the largest mid whose square fits.
 * Time: O(log x)   Space: O(1)
 */

class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;
        long lo = 1, hi = x / 2;
        while (lo <= hi) {
            long mid = (lo + hi) / 2;
            if (mid * mid == x) return (int) mid;
            if (mid * mid < x) lo = mid + 1;
            else hi = mid - 1;
        }
        return (int) hi;
    }
}
