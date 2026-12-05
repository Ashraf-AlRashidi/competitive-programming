/*
 * LeetCode 230. Kth Smallest Element in a BST  (Medium)
 * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 *
 * Idea: Iterative inorder traversal, counting nodes until the k-th is reached.
 * Time: O(h + k)   Space: O(h)
 */

import java.util.*;
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) { st.push(cur); cur = cur.left; }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1;
    }
}
