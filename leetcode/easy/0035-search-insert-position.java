/*
 * LeetCode 35. Search Insert Position  (Easy)
 * https://leetcode.com/problems/search-insert-position/
 *
 * Idea: Binary search; the lower bound left over is the insert position.
 * Time: O(log n)   Space: O(1)
 */

class Solution {
    public int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return lo;
    }
}
