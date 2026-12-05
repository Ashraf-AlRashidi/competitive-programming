/*
 * LeetCode 168. Excel Sheet Column Title  (Easy)
 * https://leetcode.com/problems/excel-sheet-column-title/
 *
 * Idea: Repeatedly take (n-1) mod 26 as a letter and divide by 26, then reverse.
 * Time: O(log n)   Space: O(log n)
 */

class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while (columnNumber > 0) {
            columnNumber--;
            sb.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }
        return sb.reverse().toString();
    }
}
