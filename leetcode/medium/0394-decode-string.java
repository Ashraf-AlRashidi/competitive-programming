/*
 * LeetCode 394. Decode String  (Medium)
 * https://leetcode.com/problems/decode-string/
 *
 * Idea: Two stacks, one for repeat counts and one for the string built so far, unwound at each closing bracket.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public String decodeString(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> stack = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder(); int k = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) k = k * 10 + (ch - '0');
            else if (ch == '[') { counts.push(k); stack.push(cur); cur = new StringBuilder(); k = 0; }
            else if (ch == ']') {
                StringBuilder prev = stack.pop(); int t = counts.pop();
                for (int i = 0; i < t; i++) prev.append(cur);
                cur = prev;
            } else cur.append(ch);
        }
        return cur.toString();
    }
}
