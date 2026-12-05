/*
 * Codeforces 492B - Vanya and Lanterns  (Rating 1200)
 * https://codeforces.com/contest/492/problem/B
 *
 * Idea: Sort the lanterns and take half of the largest gap; the two edges only need the distance to the end.
 * Time: O(n log n)   Space: O(n)
 * Tags: binary search, implementation, math, sortings
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), l = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        double d = Math.max(a[0], l - a[n - 1]) * 2.0;
        for (int i = 1; i < n; i++) d = Math.max(d, a[i] - a[i - 1]);
        System.out.printf("%.10f%n", d / 2);
    }
}
