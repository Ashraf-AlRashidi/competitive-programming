/*
 * LeetCode 94. Binary Tree Inorder Traversal  (Easy)
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * Idea: Iterative inorder: push the left spine, pop a node, visit it, then move to its right child.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            result.add(cur.val);
            cur = cur.right;
        }
        return result;
    }
}
