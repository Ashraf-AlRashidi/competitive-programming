/*
 * HackerRank - Fraudulent Activity Notifications  (Medium, Sorting)
 * https://www.hackerrank.com/challenges/fraudulent-activity-notifications/problem
 *
 * Idea: Sliding window over a counting-sort array; the median comes from the cumulative counts.
 * Time: O(n*201)   Space: O(1)
 */

import java.util.*;
public class Solution {
    static int med2(int[] c, int d) {
        int a = kth(c, (d + 1) / 2), b = kth(c, d / 2 + 1);
        return a + b;
    }
    static int kth(int[] c, int k) { int s = 0; for (int i = 0; i < c.length; i++) { s += c[i]; if (s >= k) return i; } return 0; }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), d = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int[] c = new int[201];
        for (int i = 0; i < d; i++) c[a[i]]++;
        int res = 0;
        for (int i = d; i < n; i++) {
            if (a[i] >= med2(c, d)) res++;
            c[a[i - d]]--; c[a[i]]++;
        }
        System.out.println(res);
    }
}
