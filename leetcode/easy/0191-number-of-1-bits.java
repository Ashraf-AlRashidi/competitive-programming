/*
 * LeetCode 191. Number of 1 Bits  (Easy)
 * https://leetcode.com/problems/number-of-1-bits/
 *
 * Idea: Integer.bitCount counts the set bits directly.
 * Time: O(1)   Space: O(1)
 */

class Solution {
    public int hammingWeight(int n) {
        return Integer.bitCount(n);
    }
}
