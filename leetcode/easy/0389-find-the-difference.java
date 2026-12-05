/*
 * LeetCode 389. Find the Difference  (Easy)
 * https://leetcode.com/problems/find-the-difference/
 *
 * Idea: XOR every character of both strings; the paired letters cancel and the added one remains.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public char findTheDifference(String s, String t) {
        char x = 0;
        for (char c : s.toCharArray()) x ^= c;
        for (char c : t.toCharArray()) x ^= c;
        return x;
    }
}
