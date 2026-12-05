/*
 * LeetCode 134. Gas Station  (Medium)
 * https://leetcode.com/problems/gas-station/
 *
 * Idea: If total gas covers total cost a start exists; reset the start after every point where the tank goes negative.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, tank = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int d = gas[i] - cost[i]; total += d; tank += d;
            if (tank < 0) { start = i + 1; tank = 0; }
        }
        return total >= 0 ? start : -1;
    }
}
