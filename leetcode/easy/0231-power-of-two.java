/*
 * LeetCode 231. Power of Two  (Easy)
 * https://leetcode.com/problems/power-of-two/
 *
 * Idea: A power of two has exactly one set bit, so n & (n - 1) is zero.
 * Time: O(1)   Space: O(1)
 */

class Solution {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
