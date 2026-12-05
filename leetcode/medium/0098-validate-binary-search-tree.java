/*
 * LeetCode 98. Validate Binary Search Tree  (Medium)
 * https://leetcode.com/problems/validate-binary-search-tree/
 *
 * Idea: Recurse with an open (low, high) range that tightens at every node.
 * Time: O(n)   Space: O(h)
 */

class Solution {
    public boolean isValidBST(TreeNode root) { return check(root, Long.MIN_VALUE, Long.MAX_VALUE); }
    private boolean check(TreeNode n, long lo, long hi) {
        if (n == null) return true;
        if (n.val <= lo || n.val >= hi) return false;
        return check(n.left, lo, n.val) && check(n.right, n.val, hi);
    }
}
