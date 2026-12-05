/*
 * LeetCode 179. Largest Number  (Medium)
 * https://leetcode.com/problems/largest-number/
 *
 * Idea: Sort the strings with comparator (b + a) vs (a + b) and join; a leading zero means the answer is 0.
 * Time: O(n log n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public String largestNumber(int[] nums) {
        String[] s = new String[nums.length];
        for (int i = 0; i < nums.length; i++) s[i] = String.valueOf(nums[i]);
        Arrays.sort(s, new Comparator<String>() {
            public int compare(String a, String b) { return (b + a).compareTo(a + b); }
        });
        if (s[0].equals("0")) return "0";
        StringBuilder sb = new StringBuilder();
        for (String x : s) sb.append(x);
        return sb.toString();
    }
}
