/*
 * LeetCode 205. Isomorphic Strings  (Easy)
 * https://leetcode.com/problems/isomorphic-strings/
 *
 * Idea: Store the last-seen position for each character in both strings and require they always agree.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] a = new int[256], b = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char x = s.charAt(i), y = t.charAt(i);
            if (a[x] != b[y]) return false;
            a[x] = b[y] = i + 1;
        }
        return true;
    }
}
