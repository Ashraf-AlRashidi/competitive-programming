/*
 * LeetCode 41. First Missing Positive  (Hard)
 * https://leetcode.com/problems/first-missing-positive/
 *
 * Idea: Swap each value into position value-1, then the first index that does not hold i+1 is the answer.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++)
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int t = nums[nums[i] - 1]; nums[nums[i] - 1] = nums[i]; nums[i] = t;
            }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
