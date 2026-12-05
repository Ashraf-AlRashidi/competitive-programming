/*
 * LeetCode 50. Pow(x, n)  (Medium)
 * https://leetcode.com/problems/powx-n/
 *
 * Idea: Binary exponentiation: square the half result and multiply once more when the exponent is odd.
 * Time: O(log n)   Space: O(log n)
 */

class Solution {
    public double myPow(double x, int n) {
        long p = n;
        if (p < 0) { p = -p; return 1.0 / pw(x, p); }
        return pw(x, p);
    }
    private double pw(double x, long p) {
        if (p == 0) return 1.0;
        double h = pw(x, p / 2);
        return (p % 2 == 0) ? h * h : h * h * x;
    }
}
