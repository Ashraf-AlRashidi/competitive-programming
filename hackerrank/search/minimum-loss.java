/*
 * HackerRank - Minimum Loss  (Medium, Search)
 * https://www.hackerrank.com/challenges/minimum-loss/problem
 *
 * Idea: Sort the prices while keeping the original indices; the answer is the smallest rise between neighbours whose order is reversed.
 * Time: O(n log n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[][] p = new long[n][2];
        for (int i = 0; i < n; i++) { p[i][0] = sc.nextLong(); p[i][1] = i; }
        Arrays.sort(p, new Comparator<long[]>() { public int compare(long[] x, long[] y) { return Long.compare(x[0], y[0]); } });
        long best = Long.MAX_VALUE;
        for (int i = 1; i < n; i++) if (p[i][1] < p[i - 1][1]) best = Math.min(best, p[i][0] - p[i - 1][0]);
        System.out.println(best);
    }
}
