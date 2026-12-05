/*
 * LeetCode 75. Sort Colors  (Medium)
 * https://leetcode.com/problems/sort-colors/
 *
 * Idea: Dutch national flag: three pointers keep 0s on the left, 2s on the right and 1s in between.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public void sortColors(int[] nums) {
        int lo = 0, mid = 0, hi = nums.length - 1;
        while (mid <= hi) {
            if (nums[mid] == 0) { int t = nums[lo]; nums[lo] = nums[mid]; nums[mid] = t; lo++; mid++; }
            else if (nums[mid] == 2) { int t = nums[hi]; nums[hi] = nums[mid]; nums[mid] = t; hi--; }
            else mid++;
        }
    }
}
