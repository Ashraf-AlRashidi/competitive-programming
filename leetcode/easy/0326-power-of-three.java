/*
 * LeetCode 326. Power of Three  (Easy)
 * https://leetcode.com/problems/power-of-three/
 *
 * Idea: Divide out threes while divisible; the number must reduce to exactly one.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean isPowerOfThree(int n) {
        if (n < 1) return false;
        while (n % 3 == 0) n /= 3;
        return n == 1;
    }
}
