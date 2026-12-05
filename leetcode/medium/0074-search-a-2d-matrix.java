/*
 * LeetCode 74. Search a 2D Matrix  (Medium)
 * https://leetcode.com/problems/search-a-2d-matrix/
 *
 * Idea: Treat the matrix as one sorted array and binary search with mid / cols and mid % cols.
 * Time: O(log(m*n))   Space: O(1)
 */

class Solution {
    public boolean searchMatrix(int[][] m, int target) {
        int R = m.length, C = m[0].length, lo = 0, hi = R * C - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2, v = m[mid / C][mid % C];
            if (v == target) return true;
            if (v < target) lo = mid + 1; else hi = mid - 1;
        }
        return false;
    }
}
