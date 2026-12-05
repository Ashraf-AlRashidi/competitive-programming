/*
 * LeetCode 397. Integer Replacement  (Medium)
 * https://leetcode.com/problems/integer-replacement/
 *
 * Idea: Halve when even; when odd, step down for 3 or numbers ending in 01 and up otherwise.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int integerReplacement(int n) {
        long x = n; int c = 0;
        while (x != 1) {
            if ((x & 1) == 0) x >>= 1;
            else if (x == 3 || (x & 3) == 1) x--;
            else x++;
            c++;
        }
        return c;
    }
}
