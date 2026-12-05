/*
 * LeetCode 287. Find the Duplicate Number  (Medium)
 * https://leetcode.com/problems/find-the-duplicate-number/
 *
 * Idea: Treat values as next pointers; Floyd cycle detection finds the cycle entrance, which is the duplicate.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do { slow = nums[slow]; fast = nums[nums[fast]]; } while (slow != fast);
        slow = nums[0];
        while (slow != fast) { slow = nums[slow]; fast = nums[fast]; }
        return slow;
    }
}
