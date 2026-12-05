/*
 * LeetCode 238. Product of Array Except Self  (Medium)
 * https://leetcode.com/problems/product-of-array-except-self/
 *
 * Idea: Prefix products in the result array, then a suffix product sweep multiplied in.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        for (int i = 1; i < n; i++) res[i] = res[i - 1] * nums[i - 1];
        int r = 1;
        for (int i = n - 1; i >= 0; i--) { res[i] *= r; r *= nums[i]; }
        return res;
    }
}
