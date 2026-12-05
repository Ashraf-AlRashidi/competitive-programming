/*
 * LeetCode 150. Evaluate Reverse Polish Notation  (Medium)
 * https://leetcode.com/problems/evaluate-reverse-polish-notation/
 *
 * Idea: Push numbers on a stack; an operator pops two operands and pushes the result.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String t : tokens) {
            if (t.equals("+")) st.push(st.pop() + st.pop());
            else if (t.equals("-")) { int b = st.pop(), a = st.pop(); st.push(a - b); }
            else if (t.equals("*")) st.push(st.pop() * st.pop());
            else if (t.equals("/")) { int b = st.pop(), a = st.pop(); st.push(a / b); }
            else st.push(Integer.parseInt(t));
        }
        return st.pop();
    }
}
