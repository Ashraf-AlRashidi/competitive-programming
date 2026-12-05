/*
 * LeetCode 44. Wildcard Matching  (Hard)
 * https://leetcode.com/problems/wildcard-matching/
 *
 * Idea: Greedy scan that remembers the last star and the position it matched from, backtracking only to that star.
 * Time: O(n*m)   Space: O(1)
 */

class Solution {
    public boolean isMatch(String s, String p) {
        int i = 0, j = 0, star = -1, mark = 0;
        while (i < s.length()) {
            if (j < p.length() && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) { i++; j++; }
            else if (j < p.length() && p.charAt(j) == '*') { star = j++; mark = i; }
            else if (star != -1) { j = star + 1; i = ++mark; }
            else return false;
        }
        while (j < p.length() && p.charAt(j) == '*') j++;
        return j == p.length();
    }
}
