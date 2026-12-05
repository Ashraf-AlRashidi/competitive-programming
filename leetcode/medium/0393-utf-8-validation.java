/*
 * LeetCode 393. UTF-8 Validation  (Medium)
 * https://leetcode.com/problems/utf-8-validation/
 *
 * Idea: Count the continuation bytes promised by each leading byte and consume them.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public boolean validUtf8(int[] data) {
        int need = 0;
        for (int d : data) {
            d &= 0xFF;
            if (need == 0) {
                if ((d >> 7) == 0) need = 0;
                else if ((d >> 5) == 6) need = 1;
                else if ((d >> 4) == 14) need = 2;
                else if ((d >> 3) == 30) need = 3;
                else return false;
            } else {
                if ((d >> 6) != 2) return false;
                need--;
            }
        }
        return need == 0;
    }
}
