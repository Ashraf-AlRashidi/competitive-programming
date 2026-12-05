/*
 * LeetCode 260. Single Number III  (Medium)
 * https://leetcode.com/problems/single-number-iii/
 *
 * Idea: XOR everything to get a ^ b, split the numbers by its lowest set bit and XOR each group.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int[] singleNumber(int[] nums) {
        int x = 0; for (int v : nums) x ^= v;
        int low = x & -x; int a = 0, b = 0;
        for (int v : nums) { if ((v & low) == 0) a ^= v; else b ^= v; }
        return new int[]{a, b};
    }
}
