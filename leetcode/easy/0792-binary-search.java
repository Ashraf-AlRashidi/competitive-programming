/*
 * LeetCode 792. Binary Search  (Easy)
 * https://leetcode.com/problems/binary-search/
 *
 * Idea: Halve the range until the target is found or the range is empty.
 * Time: O(log n)   Space: O(1)
 */

class Solution {
    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
