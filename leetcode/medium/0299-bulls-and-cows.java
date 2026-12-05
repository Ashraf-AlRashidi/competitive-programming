/*
 * LeetCode 299. Bulls and Cows  (Medium)
 * https://leetcode.com/problems/bulls-and-cows/
 *
 * Idea: Count exact matches as bulls; tally the leftover digits of both strings and sum the minimum counts as cows.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0, cows = 0; int[] a = new int[10], b = new int[10];
        for (int i = 0; i < secret.length(); i++) {
            char x = secret.charAt(i), y = guess.charAt(i);
            if (x == y) bulls++; else { a[x - '0']++; b[y - '0']++; }
        }
        for (int d = 0; d < 10; d++) cows += Math.min(a[d], b[d]);
        return bulls + "A" + cows + "B";
    }
}
