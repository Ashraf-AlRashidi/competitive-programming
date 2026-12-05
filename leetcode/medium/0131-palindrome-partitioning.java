/*
 * LeetCode 131. Palindrome Partitioning  (Medium)
 * https://leetcode.com/problems/palindrome-partitioning/
 *
 * Idea: Backtrack over cut positions, extending the path only with palindromic prefixes.
 * Time: O(n * 2^n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        go(s, 0, new ArrayList<String>(), res);
        return res;
    }
    private void go(String s, int i, List<String> cur, List<List<String>> res) {
        if (i == s.length()) { res.add(new ArrayList<String>(cur)); return; }
        for (int j = i; j < s.length(); j++) {
            if (pal(s, i, j)) { cur.add(s.substring(i, j + 1)); go(s, j + 1, cur, res); cur.remove(cur.size() - 1); }
        }
    }
    private boolean pal(String s, int i, int j) {
        while (i < j) if (s.charAt(i++) != s.charAt(j--)) return false;
        return true;
    }
}
