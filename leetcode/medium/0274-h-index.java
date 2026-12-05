/*
 * LeetCode 274. H-Index  (Medium)
 * https://leetcode.com/problems/h-index/
 *
 * Idea: Sort ascending; the first index where citations[i] >= n - i gives h = n - i.
 * Time: O(n log n)   Space: O(1)
 */

import java.util.*;
class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations); int n = citations.length;
        for (int i = 0; i < n; i++) if (citations[i] >= n - i) return n - i;
        return 0;
    }
}
