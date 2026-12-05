/*
 * LeetCode 17. Letter Combinations of a Phone Number  (Medium)
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 *
 * Idea: Backtrack over the letters of each digit.
 * Time: O(4^n)   Space: O(n)
 */

import java.util.*;
class Solution {
    private static final String[] MAP = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.isEmpty()) return res;
        bt(digits, 0, new StringBuilder(), res);
        return res;
    }
    private void bt(String d, int i, StringBuilder cur, List<String> res) {
        if (i == d.length()) { res.add(cur.toString()); return; }
        for (char c : MAP[d.charAt(i) - '2'].toCharArray()) {
            cur.append(c); bt(d, i + 1, cur, res); cur.deleteCharAt(cur.length() - 1);
        }
    }
}
