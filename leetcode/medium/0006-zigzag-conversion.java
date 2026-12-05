/*
 * LeetCode 6. Zigzag Conversion  (Medium)
 * https://leetcode.com/problems/zigzag-conversion/
 *
 * Idea: Append each character to the current row and bounce the row index between the top and bottom.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1) return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) rows[i] = new StringBuilder();
        int r = 0, dir = 1;
        for (char c : s.toCharArray()) {
            rows[r].append(c);
            if (r == 0) dir = 1; else if (r == numRows - 1) dir = -1;
            r += dir;
        }
        StringBuilder sb = new StringBuilder();
        for (StringBuilder row : rows) sb.append(row);
        return sb.toString();
    }
}
