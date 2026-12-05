/*
 * LeetCode 344. Reverse String  (Easy)
 * https://leetcode.com/problems/reverse-string/
 *
 * Idea: Swap characters from both ends moving inward.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public void reverseString(char[] s) {
        int i = 0, j = s.length - 1;
        while (i < j) {
            char t = s[i]; s[i] = s[j]; s[j] = t;
            i++; j--;
        }
    }
}
