/*
 * LeetCode 151. Reverse Words in a String  (Medium)
 * https://leetcode.com/problems/reverse-words-in-a-string/
 *
 * Idea: Trim, split on runs of whitespace and join the words in reverse order with single spaces.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public String reverseWords(String s) {
        String[] p = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = p.length - 1; i >= 0; i--) { sb.append(p[i]); if (i > 0) sb.append(' '); }
        return sb.toString();
    }
}
