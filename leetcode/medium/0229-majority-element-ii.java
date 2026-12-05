/*
 * LeetCode 229. Majority Element II  (Medium)
 * https://leetcode.com/problems/majority-element-ii/
 *
 * Idea: Boyer-Moore with two candidates, then count both to confirm they exceed n/3.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1 = 0, c2 = 0, n1 = 0, n2 = 1;
        for (int v : nums) {
            if (v == n1) c1++;
            else if (v == n2) c2++;
            else if (c1 == 0) { n1 = v; c1 = 1; }
            else if (c2 == 0) { n2 = v; c2 = 1; }
            else { c1--; c2--; }
        }
        int a = 0, b = 0;
        for (int v : nums) { if (v == n1) a++; else if (v == n2) b++; }
        List<Integer> res = new ArrayList<>();
        if (a > nums.length / 3) res.add(n1);
        if (b > nums.length / 3) res.add(n2);
        return res;
    }
}
