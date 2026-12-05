/*
 * LeetCode 240. Search a 2D Matrix II  (Medium)
 * https://leetcode.com/problems/search-a-2d-matrix-ii/
 *
 * Idea: Start at the top-right corner and move left when too big, down when too small.
 * Time: O(m + n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = 0, c = matrix[0].length - 1;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) return true;
            if (matrix[r][c] > target) c--; else r++;
        }
        return false;
    }
}
