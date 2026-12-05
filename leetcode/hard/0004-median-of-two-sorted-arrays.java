/*
 * LeetCode 4. Median of Two Sorted Arrays  (Hard)
 * https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Idea: Binary search the split point on the smaller array so the left halves are both no larger than the right halves.
 * Time: O(log min(m,n))   Space: O(1)
 */

class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) return findMedianSortedArrays(b, a);
        int m = a.length, n = b.length, lo = 0, hi = m, half = (m + n + 1) / 2;
        while (lo <= hi) {
            int i = (lo + hi) / 2, j = half - i;
            int aL = i == 0 ? Integer.MIN_VALUE : a[i - 1], aR = i == m ? Integer.MAX_VALUE : a[i];
            int bL = j == 0 ? Integer.MIN_VALUE : b[j - 1], bR = j == n ? Integer.MAX_VALUE : b[j];
            if (aL <= bR && bL <= aR) {
                if ((m + n) % 2 == 1) return Math.max(aL, bL);
                return (Math.max(aL, bL) + Math.min(aR, bR)) / 2.0;
            } else if (aL > bR) hi = i - 1; else lo = i + 1;
        }
        return 0;
    }
}
