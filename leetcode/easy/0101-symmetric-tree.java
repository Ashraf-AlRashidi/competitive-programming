/*
 * LeetCode 101. Symmetric Tree  (Easy)
 * https://leetcode.com/problems/symmetric-tree/
 *
 * Idea: Mirror check: left of one subtree against right of the other.
 * Time: O(n)   Space: O(h)
 */

class Solution {
    public boolean isSymmetric(TreeNode root) {
        return root == null || mirror(root.left, root.right);
    }

    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
