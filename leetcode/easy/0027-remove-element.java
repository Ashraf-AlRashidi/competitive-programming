/*
 * LeetCode 27. Remove Element  (Easy)
 * https://leetcode.com/problems/remove-element/
 *
 * Idea: Compact the values that differ from val to the front and return the new length.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) nums[k++] = nums[i];
        }
        return k;
    }
}
