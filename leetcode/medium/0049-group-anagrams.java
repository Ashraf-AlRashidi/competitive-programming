/*
 * LeetCode 49. Group Anagrams  (Medium)
 * https://leetcode.com/problems/group-anagrams/
 *
 * Idea: Use the sorted word as the hash key and collect the words sharing it.
 * Time: O(n*k log k)   Space: O(n*k)
 */

import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            map.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
