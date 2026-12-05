/*
 * LeetCode 167. Two Sum II - Input Array Is Sorted  (Medium)
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * Idea: Two pointers from both ends, moving the one that brings the sum toward the target.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0, j = numbers.length - 1;
        while (i < j) {
            int s = numbers[i] + numbers[j];
            if (s == target) return new int[]{i + 1, j + 1};
            if (s < target) i++; else j--;
        }
        return new int[0];
    }
}
