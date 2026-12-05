/*
 * LeetCode 84. Largest Rectangle in Histogram  (Hard)
 * https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * Idea: Monotonic stack of increasing bar indices; each bar is popped when a shorter one arrives and its width is measured.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int largestRectangleArea(int[] h) {
        int n = h.length, best = 0;
        int[] st = new int[n + 1];
        int sp = 0;
        for (int i = 0; i <= n; i++) {
            int cur = i == n ? 0 : h[i];
            while (sp > 0 && h[st[sp - 1]] >= cur) {
                int height = h[st[--sp]];
                int left = sp == 0 ? -1 : st[sp - 1];
                best = Math.max(best, height * (i - left - 1));
            }
            st[sp++] = i;
        }
        return best;
    }
}
