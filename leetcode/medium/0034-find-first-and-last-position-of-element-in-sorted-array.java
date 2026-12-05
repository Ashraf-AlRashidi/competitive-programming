/*
 * LeetCode 34. Find First and Last Position of Element in Sorted Array  (Medium)
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Idea: Two binary searches, one biased left for the first index and one biased right for the last.
 * Time: O(log n)   Space: O(1)
 */

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l = 0, r = nums.length - 1, first = -1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (nums[m] >= target) { if (nums[m] == target) first = m; r = m - 1; }
            else l = m + 1;
        }
        if (first == -1) return new int[]{-1, -1};
        int last = first;
        l = first; r = nums.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (nums[m] <= target) { if (nums[m] == target) last = m; l = m + 1; }
            else r = m - 1;
        }
        return new int[]{first, last};
    }
}
