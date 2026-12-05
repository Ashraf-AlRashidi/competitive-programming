/*
 * LeetCode 387. First Unique Character in a String  (Easy)
 * https://leetcode.com/problems/first-unique-character-in-a-string/
 *
 * Idea: Count the letters, then return the first index whose letter count is one.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int firstUniqChar(String s) {
        int[] f = new int[26];
        for (char c : s.toCharArray()) f[c - 'a']++;
        for (int i = 0; i < s.length(); i++) if (f[s.charAt(i) - 'a'] == 1) return i;
        return -1;
    }
}
