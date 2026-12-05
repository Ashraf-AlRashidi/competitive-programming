/*
 * LeetCode 32. Longest Valid Parentheses  (Hard)
 * https://leetcode.com/problems/longest-valid-parentheses/
 *
 * Idea: Stack of indices with a base marker; the widest gap after each pop is the answer.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public int longestValidParentheses(String s) {
        int best = 0;
        java.util.Deque<Integer> st = new java.util.ArrayDeque<>();
        st.push(-1);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') st.push(i);
            else {
                st.pop();
                if (st.isEmpty()) st.push(i); else best = Math.max(best, i - st.peek());
            }
        }
        return best;
    }
}
