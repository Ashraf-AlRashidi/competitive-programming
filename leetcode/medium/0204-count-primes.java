/*
 * LeetCode 204. Count Primes  (Medium)
 * https://leetcode.com/problems/count-primes/
 *
 * Idea: Sieve of Eratosthenes marking multiples starting from i*i.
 * Time: O(n log log n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int countPrimes(int n) {
        if (n < 3) return 0;
        boolean[] comp = new boolean[n]; int c = 0;
        for (int i = 2; i < n; i++) {
            if (!comp[i]) { c++; for (long j = (long) i * i; j < n; j += i) comp[(int) j] = true; }
        }
        return c;
    }
}
