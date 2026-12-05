/*
 * HackerRank - Almost Sorted  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/almost-sorted/problem
 *
 * Idea: Find the first and last positions that differ from the sorted array, then test a single swap and a reverse.
 * Time: O(n log n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int[] b = a.clone();
        Arrays.sort(b);
        int l = 0, r = n - 1;
        while (l < n && a[l] == b[l]) l++;
        if (l == n) { System.out.println("yes"); return; }
        while (a[r] == b[r]) r--;
        int[] c = a.clone();
        int t = c[l]; c[l] = c[r]; c[r] = t;
        if (Arrays.equals(c, b)) { System.out.println("yes\nswap " + (l + 1) + " " + (r + 1)); return; }
        c = a.clone();
        for (int i = l, j = r; i < j; i++, j--) { t = c[i]; c[i] = c[j]; c[j] = t; }
        if (Arrays.equals(c, b)) System.out.println("yes\nreverse " + (l + 1) + " " + (r + 1));
        else System.out.println("no");
    }
}
