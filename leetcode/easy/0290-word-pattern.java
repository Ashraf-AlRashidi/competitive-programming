/*
 * LeetCode 290. Word Pattern  (Easy)
 * https://leetcode.com/problems/word-pattern/
 *
 * Idea: Keep maps in both directions between pattern letters and words, and check the lengths match.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] w = s.split(" ");
        if (w.length != pattern.length()) return false;
        Map<Character, String> m = new HashMap<>(); Map<String, Character> r = new HashMap<>();
        for (int i = 0; i < w.length; i++) {
            char c = pattern.charAt(i);
            if (m.containsKey(c) && !m.get(c).equals(w[i])) return false;
            if (r.containsKey(w[i]) && r.get(w[i]) != c) return false;
            m.put(c, w[i]); r.put(w[i], c);
        }
        return true;
    }
}
