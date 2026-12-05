/*
 * LeetCode 216. Combination Sum III  (Medium)
 * https://leetcode.com/problems/combination-sum-iii/
 *
 * Idea: Backtrack over digits 1 to 9 in increasing order, taking exactly k digits that sum to n.
 * Time: O(C(9, k) * k)   Space: O(k)
 */

import java.util.*;
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        go(1, k, n, new ArrayList<Integer>(), res);
        return res;
    }
    private void go(int start, int k, int n, List<Integer> cur, List<List<Integer>> res) {
        if (k == 0) { if (n == 0) res.add(new ArrayList<Integer>(cur)); return; }
        for (int i = start; i <= 9 && i <= n; i++) { cur.add(i); go(i + 1, k - 1, n - i, cur, res); cur.remove(cur.size() - 1); }
    }
}
