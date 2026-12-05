/*
 * LeetCode 153. Find Minimum in Rotated Sorted Array  (Medium)
 * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * Idea: Binary search comparing the middle element with the right end to discard the sorted half.
 * Time: O(log n)   Space: O(1)
 */

class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int m = (l + r) / 2;
            if (nums[m] > nums[r]) l = m + 1; else r = m;
        }
        return nums[l];
    }
}
