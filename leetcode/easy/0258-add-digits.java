/*
 * LeetCode 258. Add Digits  (Easy)
 * https://leetcode.com/problems/add-digits/
 *
 * Idea: The digital root is 1 + (n - 1) % 9, with 0 handled separately.
 * Time: O(1)   Space: O(1)
 */

class Solution {
    public int addDigits(int num) {
        if (num == 0) return 0;
        return 1 + (num - 1) % 9;
    }
}
