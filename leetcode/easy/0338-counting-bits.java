/*
 * LeetCode 338. Counting Bits  (Easy)
 * https://leetcode.com/problems/counting-bits/
 *
 * Idea: bits[i] = bits[i >> 1] + (i & 1).
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int[] countBits(int n) {
        int[] r = new int[n + 1];
        for (int i = 1; i <= n; i++) r[i] = r[i >> 1] + (i & 1);
        return r;
    }
}
