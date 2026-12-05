/*
 * LeetCode 136. Single Number  (Easy)
 * https://leetcode.com/problems/single-number/
 *
 * Idea: XOR all values; pairs cancel and the unique value remains.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int n : nums) {
            result ^= n;
        }
        return result;
    }
}
