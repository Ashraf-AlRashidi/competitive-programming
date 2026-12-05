/*
 * LeetCode 39. Combination Sum  (Medium)
 * https://leetcode.com/problems/combination-sum/
 *
 * Idea: Backtracking that may reuse the same candidate and moves on only when the remainder is exhausted or negative.
 * Time: O(2^t)   Space: O(t)
 */

import java.util.*;
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        bt(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }
    private void bt(int[] c, int i, int rem, List<Integer> cur, List<List<Integer>> res) {
        if (rem == 0) { res.add(new ArrayList<>(cur)); return; }
        if (i == c.length || rem < 0) return;
        cur.add(c[i]); bt(c, i, rem - c[i], cur, res);
        cur.remove(cur.size() - 1);
        bt(c, i + 1, rem, cur, res);
    }
}
