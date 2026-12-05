/*
 * LeetCode 48. Rotate Image  (Medium)
 * https://leetcode.com/problems/rotate-image/
 *
 * Idea: Transpose the matrix, then reverse every row.
 * Time: O(n^2)   Space: O(1)
 */

class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) {
                int t = matrix[i][j]; matrix[i][j] = matrix[j][i]; matrix[j][i] = t;
            }
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n / 2; j++) {
                int t = matrix[i][j]; matrix[i][j] = matrix[i][n - 1 - j]; matrix[i][n - 1 - j] = t;
            }
    }
}
