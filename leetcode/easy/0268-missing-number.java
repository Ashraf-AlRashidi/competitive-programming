/*
 * LeetCode 268. Missing Number  (Easy)
 * https://leetcode.com/problems/missing-number/
 *
 * Idea: Subtract the array sum from n(n+1)/2.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = n * (n + 1) / 2;
        for (int v : nums) sum -= v;
        return sum;
    }
}
