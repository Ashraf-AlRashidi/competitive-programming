/*
 * LeetCode 1019. Squares of a Sorted Array  (Easy)
 * https://leetcode.com/problems/squares-of-a-sorted-array/
 *
 * Idea: The largest square sits at one of the two ends, so fill the result from the back with two pointers.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int i = 0, j = n - 1, k = n - 1;
        while (i <= j) {
            int a = nums[i] * nums[i], b = nums[j] * nums[j];
            if (a > b) { res[k--] = a; i++; }
            else { res[k--] = b; j--; }
        }
        return res;
    }
}
