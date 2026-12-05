/*
 * LeetCode 343. Integer Break  (Medium)
 * https://leetcode.com/problems/integer-break/
 *
 * Idea: Break into as many 3s as possible; a remainder of 1 becomes 2+2 instead.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int integerBreak(int n) {
        if (n <= 3) return n - 1;
        int r = n % 3; int p = n / 3;
        if (r == 0) return (int) Math.pow(3, p);
        if (r == 1) return (int) Math.pow(3, p - 1) * 4;
        return (int) Math.pow(3, p) * 2;
    }
}
