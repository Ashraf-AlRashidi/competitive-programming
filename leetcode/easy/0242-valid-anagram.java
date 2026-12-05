/*
 * LeetCode 242. Valid Anagram  (Easy)
 * https://leetcode.com/problems/valid-anagram/
 *
 * Idea: Count letters up for s and down for t; every counter must return to zero.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
            cnt[t.charAt(i) - 'a']--;
        }
        for (int c : cnt) if (c != 0) return false;
        return true;
    }
}
