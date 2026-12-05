/*
 * Codeforces 489B - BerSU Ball  (Rating 1200)
 * https://codeforces.com/contest/489/problem/B
 *
 * Idea: Sort both arrays and match with two pointers, pairing whenever the skill gap is at most 1.
 * Time: O(n log n)   Space: O(1)
 * Tags: dfs and similar, dp, graph matchings, greedy
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        Arrays.sort(a); Arrays.sort(b);
        int i = 0, j = 0, c = 0;
        while (i < n && j < m) {
            if (Math.abs(a[i] - b[j]) <= 1) { c++; i++; j++; }
            else if (a[i] < b[j]) i++; else j++;
        }
        System.out.println(c);
    }
}
