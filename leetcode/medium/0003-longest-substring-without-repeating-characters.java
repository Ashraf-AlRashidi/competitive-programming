/*
 * LeetCode 3. Longest Substring Without Repeating Characters  (Medium)
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * Idea: Store the last index of each character and jump the window start past a repeat.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] last = new int[128];
        java.util.Arrays.fill(last, -1);
        int best = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last[c] >= start) start = last[c] + 1;
            last[c] = i;
            best = Math.max(best, i - start + 1);
        }
        return best;
    }
}
