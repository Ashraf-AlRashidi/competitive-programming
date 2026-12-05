/*
 * LeetCode 22. Generate Parentheses  (Medium)
 * https://leetcode.com/problems/generate-parentheses/
 *
 * Idea: Backtrack, adding an opening while any remain and a closing only when it keeps the string balanced.
 * Time: O(4^n / sqrt n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        bt(n, 0, 0, new StringBuilder(), res);
        return res;
    }
    private void bt(int n, int open, int close, StringBuilder cur, List<String> res) {
        if (cur.length() == 2 * n) { res.add(cur.toString()); return; }
        if (open < n) { cur.append('('); bt(n, open + 1, close, cur, res); cur.deleteCharAt(cur.length() - 1); }
        if (close < open) { cur.append(')'); bt(n, open, close + 1, cur, res); cur.deleteCharAt(cur.length() - 1); }
    }
}
