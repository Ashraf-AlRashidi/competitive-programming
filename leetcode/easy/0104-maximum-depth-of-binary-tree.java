/*
 * LeetCode 104. Maximum Depth of Binary Tree  (Easy)
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 *
 * Idea: Depth is one plus the deeper of the two subtrees.
 * Time: O(n)   Space: O(h)
 */

class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
