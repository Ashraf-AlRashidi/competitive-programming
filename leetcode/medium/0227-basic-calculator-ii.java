/*
 * LeetCode 227. Basic Calculator II  (Medium)
 * https://leetcode.com/problems/basic-calculator-ii/
 *
 * Idea: Stack of terms: push signed numbers for + and -, and fold * and / into the top immediately.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int calculate(String s) {
        Deque<Integer> st = new ArrayDeque<>();
        int num = 0; char op = '+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) num = num * 10 + (c - '0');
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                if (op == '+') st.push(num);
                else if (op == '-') st.push(-num);
                else if (op == '*') st.push(st.pop() * num);
                else st.push(st.pop() / num);
                op = c; num = 0;
            }
        }
        int sum = 0; for (int v : st) sum += v;
        return sum;
    }
}
