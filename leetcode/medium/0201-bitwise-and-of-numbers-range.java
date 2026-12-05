/*
 * LeetCode 201. Bitwise AND of Numbers Range  (Medium)
 * https://leetcode.com/problems/bitwise-and-of-numbers-range/
 *
 * Idea: The answer is the common binary prefix of left and right; shift both until they match, then shift back.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left != right) { left >>= 1; right >>= 1; shift++; }
        return left << shift;
    }
}
