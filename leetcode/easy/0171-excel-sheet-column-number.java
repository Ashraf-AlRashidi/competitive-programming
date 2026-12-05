/*
 * LeetCode 171. Excel Sheet Column Number  (Easy)
 * https://leetcode.com/problems/excel-sheet-column-number/
 *
 * Idea: Accumulate base-26: res = res * 26 + (letter - 'A' + 1).
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int titleToNumber(String columnTitle) {
        int res = 0;
        for (char c : columnTitle.toCharArray()) {
            res = res * 26 + (c - 'A' + 1);
        }
        return res;
    }
}
