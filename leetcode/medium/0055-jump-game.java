/*
 * LeetCode 55. Jump Game  (Medium)
 * https://leetcode.com/problems/jump-game/
 *
 * Idea: Track the furthest index reachable so far; if the scan passes it, the end is unreachable.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public boolean canJump(int[] nums) {
        int reach = 0;
        for (int i = 0; i < nums.length && i <= reach; i++) reach = Math.max(reach, i + nums[i]);
        return reach >= nums.length - 1;
    }
}
