/*
 * LeetCode 121. Best Time to Buy and Sell Stock  (Easy)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Idea: Track the lowest price so far and the best profit from selling after it.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE, best = 0;
        for (int p : prices) {
            if (p < min) min = p;
            else if (p - min > best) best = p - min;
        }
        return best;
    }
}
