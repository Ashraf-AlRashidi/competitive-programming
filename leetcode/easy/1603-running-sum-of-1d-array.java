/*
 * LeetCode 1603. Running Sum of 1d Array  (Easy)
 * https://leetcode.com/problems/running-sum-of-1d-array/
 *
 * Idea: Add each element to its predecessor in place.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) nums[i] += nums[i - 1];
        return nums;
    }
}
