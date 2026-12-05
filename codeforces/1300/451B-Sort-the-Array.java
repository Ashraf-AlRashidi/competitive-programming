/*
 * Codeforces 451B - Sort the Array  (Rating 1300)
 * https://codeforces.com/contest/451/problem/B
 *
 * Idea: Compare with the sorted array, reverse the mismatched segment and check it now matches.
 * Time: O(n log n)   Space: O(n)
 * Tags: implementation, sortings
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int[] b = a.clone();
        Arrays.sort(b);
        int l = 0, r = n - 1;
        while (l < n && a[l] == b[l]) l++;
        if (l == n) { System.out.println("yes\n1 1"); return; }
        while (a[r] == b[r]) r--;
        for (int i = l, j = r; i < j; i++, j--) { int t = a[i]; a[i] = a[j]; a[j] = t; }
        System.out.println(Arrays.equals(a, b) ? "yes\n" + (l + 1) + " " + (r + 1) : "no");
    }
}
