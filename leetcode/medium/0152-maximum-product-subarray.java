/*
 * LeetCode 152. Maximum Product Subarray  (Medium)
 * https://leetcode.com/problems/maximum-product-subarray/
 *
 * Idea: Track the maximum and minimum product ending at each index, since a negative flips them.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int maxProduct(int[] nums) {
        int mx = nums[0], mn = nums[0], res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int a = mx * x, b = mn * x;
            mx = Math.max(x, Math.max(a, b));
            mn = Math.min(x, Math.min(a, b));
            res = Math.max(res, mx);
        }
        return res;
    }
}
