/*
 * LeetCode 383. Ransom Note  (Easy)
 * https://leetcode.com/problems/ransom-note/
 *
 * Idea: Count the magazine letters and spend one for each letter of the note.
 * Time: O(n + m)   Space: O(1)
 */

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] cnt = new int[26];
        for (char ch : magazine.toCharArray()) cnt[ch - 97]++;
        for (char ch : ransomNote.toCharArray()) if (--cnt[ch - 97] < 0) return false;
        return true;
    }
}
