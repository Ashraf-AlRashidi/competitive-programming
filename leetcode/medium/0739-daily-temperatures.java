/*
 * LeetCode 739. Daily Temperatures  (Medium)
 * https://leetcode.com/problems/daily-temperatures/
 *
 * Idea: Monotonic stack of indices with decreasing temperatures; a warmer day pops and answers them.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int[] dailyTemperatures(int[] t) {
        int n = t.length;
        int[] res = new int[n], st = new int[n];
        int sp = 0;
        for (int i = 0; i < n; i++) {
            while (sp > 0 && t[st[sp - 1]] < t[i]) { int j = st[--sp]; res[j] = i - j; }
            st[sp++] = i;
        }
        return res;
    }
}
