/*
 * LeetCode 1. Two Sum  (Easy)
 * https://leetcode.com/problems/two-sum/
 *
 * Idea: Remember each value's index in a hash map and look for target - nums[i] before inserting.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) return new int[]{seen.get(need), i};
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}
