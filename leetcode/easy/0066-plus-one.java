/*
 * LeetCode 66. Plus One  (Easy)
 * https://leetcode.com/problems/plus-one/
 *
 * Idea: Increment from the right; nines become zeros and carry, and an all-nine number grows by one digit.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] res = new int[digits.length + 1];
        res[0] = 1;
        return res;
    }
}
