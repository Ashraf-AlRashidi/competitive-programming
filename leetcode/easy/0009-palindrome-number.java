/*
 * LeetCode 9. Palindrome Number  (Easy)
 * https://leetcode.com/problems/palindrome-number/
 *
 * Idea: Reject negatives, then compare the digits from both ends of the string form.
 * Time: O(d)   Space: O(d)
 */

class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        String s = String.valueOf(x);
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
}
