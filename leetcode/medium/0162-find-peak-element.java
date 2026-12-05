/*
 * LeetCode 162. Find Peak Element  (Medium)
 * https://leetcode.com/problems/find-peak-element/
 *
 * Idea: Binary search on the slope: if nums[mid] < nums[mid+1] a peak lies to the right, else at mid or left.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int findPeakElement(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (nums[mid] < nums[mid + 1]) lo = mid + 1; else hi = mid;
        }
        return lo;
    }
}
