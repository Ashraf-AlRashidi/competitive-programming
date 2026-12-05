/*
 * LeetCode 102. Binary Tree Level Order Traversal  (Medium)
 * https://leetcode.com/problems/binary-tree-level-order-traversal/
 *
 * Idea: BFS processing exactly the current queue size for each level.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int sz = q.size();
            List<Integer> lvl = new ArrayList<>();
            for (int i = 0; i < sz; i++) {
                TreeNode n = q.poll();
                lvl.add(n.val);
                if (n.left != null) q.add(n.left);
                if (n.right != null) q.add(n.right);
            }
            res.add(lvl);
        }
        return res;
    }
}
