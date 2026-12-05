/*
 * LeetCode 58. Length of Last Word  (Easy)
 * https://leetcode.com/problems/length-of-last-word/
 *
 * Idea: Trim the string, split on whitespace and take the length of the final word.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int lengthOfLastWord(String s) {
        String[] parts = s.trim().split("\\s+");
        return parts[parts.length - 1].length();
    }
}
