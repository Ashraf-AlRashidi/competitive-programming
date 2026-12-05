/*
 * LeetCode 20. Valid Parentheses  (Easy)
 * https://leetcode.com/problems/valid-parentheses/
 *
 * Idea: Push openers on a stack and require the matching opener for every closer; the stack must end empty.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') st.push(c);
            else {
                if (st.isEmpty()) return false;
                char top = st.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return st.isEmpty();
    }
}
