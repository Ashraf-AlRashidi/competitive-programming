/*
 * LeetCode 1528. Kids With the Greatest Number of Candies  (Easy)
 * https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
 *
 * Idea: Compare candies[i] + extraCandies with the maximum of the array.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        for (int c : candies) max = Math.max(max, c);
        List<Boolean> res = new ArrayList<>();
        for (int c : candies) res.add(c + extraCandies >= max);
        return res;
    }
}
