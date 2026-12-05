/*
 * LeetCode 78. Subsets  (Medium)
 * https://leetcode.com/problems/subsets/
 *
 * Idea: Backtracking that either skips or takes each element.
 * Time: O(n*2^n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        bt(nums, 0, new ArrayList<>(), res);
        return res;
    }
    private void bt(int[] nums, int i, List<Integer> cur, List<List<Integer>> res) {
        if (i == nums.length) { res.add(new ArrayList<>(cur)); return; }
        bt(nums, i + 1, cur, res);
        cur.add(nums[i]);
        bt(nums, i + 1, cur, res);
        cur.remove(cur.size() - 1);
    }
}
