/*
 * LeetCode 51. N-Queens  (Hard)
 * https://leetcode.com/problems/n-queens/
 *
 * Idea: Backtrack row by row, rejecting columns and both diagonals that are already occupied.
 * Time: O(n!)   Space: O(n)
 */

import java.util.*;
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        solve(n, 0, new int[n], new boolean[n], new boolean[2 * n], new boolean[2 * n], res);
        return res;
    }
    private void solve(int n, int r, int[] pos, boolean[] cols, boolean[] d1, boolean[] d2, List<List<String>> res) {
        if (r == n) {
            List<String> b = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                char[] row = new char[n];
                Arrays.fill(row, '.');
                row[pos[i]] = 'Q';
                b.add(new String(row));
            }
            res.add(b);
            return;
        }
        for (int c = 0; c < n; c++) {
            if (cols[c] || d1[r + c] || d2[r - c + n]) continue;
            cols[c] = d1[r + c] = d2[r - c + n] = true;
            pos[r] = c;
            solve(n, r + 1, pos, cols, d1, d2, res);
            cols[c] = d1[r + c] = d2[r - c + n] = false;
        }
    }
}
