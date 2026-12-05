/*
 * LeetCode 73. Set Matrix Zeroes  (Medium)
 * https://leetcode.com/problems/set-matrix-zeroes/
 *
 * Idea: Record which rows and columns contain a zero first, then zero them in a second pass.
 * Time: O(m*n)   Space: O(m+n)
 */

class Solution {
    public void setZeroes(int[][] m) {
        int R = m.length, C = m[0].length;
        boolean[] row = new boolean[R], col = new boolean[C];
        for (int i = 0; i < R; i++) for (int j = 0; j < C; j++) if (m[i][j] == 0) { row[i] = true; col[j] = true; }
        for (int i = 0; i < R; i++) for (int j = 0; j < C; j++) if (row[i] || col[j]) m[i][j] = 0;
    }
}
