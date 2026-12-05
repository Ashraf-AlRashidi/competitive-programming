/*
 * LeetCode 26. Remove Duplicates from Sorted Array  (Easy)
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Idea: Keep a write index for the last unique value and copy forward whenever a new value appears.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) nums[k++] = nums[i];
        }
        return k;
    }
}
