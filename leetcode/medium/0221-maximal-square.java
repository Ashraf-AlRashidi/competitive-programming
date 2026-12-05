/*
 * LeetCode 221. Maximal Square  (Medium)
 * https://leetcode.com/problems/maximal-square/
 *
 * Idea: dp cell is one plus the minimum of its top, left and top-left neighbours when the cell is 1.
 * Time: O(m*n)   Space: O(m*n)
 */

import java.util.*;
class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length, best = 0;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                if (matrix[i-1][j-1] == '1') {
                    dp[i][j] = Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i][j-1])) + 1;
                    best = Math.max(best, dp[i][j]);
                }
        return best * best;
    }
}
