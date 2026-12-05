/*
 * LeetCode 392. Is Subsequence  (Easy)
 * https://leetcode.com/problems/is-subsequence/
 *
 * Idea: Walk t once with a pointer into s, advancing it on each match.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) if (s.charAt(i) == t.charAt(j)) i++;
        return i == s.length();
    }
}
