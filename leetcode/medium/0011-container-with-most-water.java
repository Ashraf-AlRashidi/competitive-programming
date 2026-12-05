/*
 * LeetCode 11. Container With Most Water  (Medium)
 * https://leetcode.com/problems/container-with-most-water/
 *
 * Idea: Two pointers from the ends; moving the shorter line is the only way to find more area.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, best = 0;
        while (l < r) {
            best = Math.max(best, Math.min(height[l], height[r]) * (r - l));
            if (height[l] < height[r]) l++; else r--;
        }
        return best;
    }
}
