/*
 * LeetCode 226. Invert Binary Tree  (Easy)
 * https://leetcode.com/problems/invert-binary-tree/
 *
 * Idea: Swap the two children and recurse into both.
 * Time: O(n)   Space: O(h)
 */

class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode tmp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(tmp);
        return root;
    }
}
