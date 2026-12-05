/*
 * LeetCode 70. Climbing Stairs  (Easy)
 * https://leetcode.com/problems/climbing-stairs/
 *
 * Idea: The number of ways follows Fibonacci; keep the last two values only.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int climbStairs(int n) {
        int a = 1, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
