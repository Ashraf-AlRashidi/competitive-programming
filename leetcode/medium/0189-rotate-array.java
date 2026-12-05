/*
 * LeetCode 189. Rotate Array  (Medium)
 * https://leetcode.com/problems/rotate-array/
 *
 * Idea: Reverse the whole array, then reverse the first k and the last n - k elements (k taken mod n).
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        rev(nums, 0, n - 1); rev(nums, 0, k - 1); rev(nums, k, n - 1);
    }
    private void rev(int[] a, int i, int j) {
        while (i < j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; }
    }
}
