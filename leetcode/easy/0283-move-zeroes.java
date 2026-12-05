/*
 * LeetCode 283. Move Zeroes  (Easy)
 * https://leetcode.com/problems/move-zeroes/
 *
 * Idea: Write the non-zero values forward, then fill the rest with zeros.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public void moveZeroes(int[] nums) {
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) nums[k++] = nums[i];
        }
        while (k < nums.length) nums[k++] = 0;
    }
}
