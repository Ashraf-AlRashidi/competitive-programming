/*
 * LeetCode 390. Elimination Game  (Medium)
 * https://leetcode.com/problems/elimination-game/
 *
 * Idea: Track the head, the step size and the direction; the head only moves on left passes or odd lengths.
 * Time: O(log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int lastRemaining(int n) {
        int head = 1, step = 1; boolean left = true;
        while (n > 1) {
            if (left || n % 2 == 1) head += step;
            n /= 2; step *= 2; left = !left;
        }
        return head;
    }
}
