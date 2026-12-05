/*
 * LeetCode 169. Majority Element  (Easy)
 * https://leetcode.com/problems/majority-element/
 *
 * Idea: Boyer-Moore voting: keep a candidate and a balance that resets at zero.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int majorityElement(int[] nums) {
        int cand = nums[0], count = 0;
        for (int v : nums) {
            if (count == 0) cand = v;
            count += (v == cand) ? 1 : -1;
        }
        return cand;
    }
}
