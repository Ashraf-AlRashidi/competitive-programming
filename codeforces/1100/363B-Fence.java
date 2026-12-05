/*
 * Codeforces 363B - Fence  (Rating 1100)
 * https://codeforces.com/contest/363/problem/B
 *
 * Idea: Prefix sums plus a sliding window of width k to find the window with the smallest sum.
 * Time: O(n)   Space: O(n)
 * Tags: brute force, dp
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        long[] p = new long[n + 1];
        for (int i = 1; i <= n; i++) p[i] = p[i - 1] + sc.nextInt();
        long best = Long.MAX_VALUE; int idx = 1;
        for (int i = k; i <= n; i++) if (p[i] - p[i - k] < best) { best = p[i] - p[i - k]; idx = i - k + 1; }
        System.out.println(idx);
    }
}
