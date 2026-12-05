/*
 * LeetCode 13. Roman to Integer  (Easy)
 * https://leetcode.com/problems/roman-to-integer/
 *
 * Idea: Add each numeral, subtracting it instead when the next numeral is larger.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> m = new HashMap<>();
        m.put('I', 1); m.put('V', 5); m.put('X', 10); m.put('L', 50);
        m.put('C', 100); m.put('D', 500); m.put('M', 1000);
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int cur = m.get(s.charAt(i));
            if (i + 1 < s.length() && cur < m.get(s.charAt(i + 1))) total -= cur;
            else total += cur;
        }
        return total;
    }
}
