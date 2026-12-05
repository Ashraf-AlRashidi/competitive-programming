/*
 * LeetCode 85. Maximal Rectangle  (Hard)
 * https://leetcode.com/problems/maximal-rectangle/
 *
 * Idea: Build a histogram height per column for every row and reuse the largest-rectangle-in-histogram routine.
 * Time: O(rows*cols)   Space: O(cols)
 */

class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;
        int C = matrix[0].length, best = 0;
        int[] h = new int[C];
        for (char[] row : matrix) {
            for (int j = 0; j < C; j++) h[j] = row[j] == '1' ? h[j] + 1 : 0;
            int[] st = new int[C + 1];
            int sp = 0;
            for (int i = 0; i <= C; i++) {
                int cur = i == C ? 0 : h[i];
                while (sp > 0 && h[st[sp - 1]] >= cur) {
                    int height = h[st[--sp]];
                    int left = sp == 0 ? -1 : st[sp - 1];
                    best = Math.max(best, height * (i - left - 1));
                }
                st[sp++] = i;
            }
        }
        return best;
    }
}
