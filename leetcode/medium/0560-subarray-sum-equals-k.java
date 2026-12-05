/*
 * LeetCode 560. Subarray Sum Equals K  (Medium)
 * https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Idea: Prefix sums with a hash map of how often each prefix occurred; add the count of sum - k.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        cnt.put(0, 1);
        int sum = 0, res = 0;
        for (int x : nums) {
            sum += x;
            res += cnt.getOrDefault(sum - k, 0);
            cnt.merge(sum, 1, Integer::sum);
        }
        return res;
    }
}
