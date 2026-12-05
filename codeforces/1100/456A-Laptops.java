/*
 * Codeforces 456A - Laptops  (Rating 1100)
 * https://codeforces.com/contest/456/problem/A
 *
 * Idea: Sort the laptops by price and check that the qualities are not increasing.
 * Time: O(n log n)   Space: O(n)
 * Tags: sortings
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][2];
        for (int i = 0; i < n; i++) { a[i][0] = sc.nextInt(); a[i][1] = sc.nextInt(); }
        Arrays.sort(a, (x, y) -> x[0] - y[0]);
        for (int i = 1; i < n; i++) if (a[i][1] < a[i - 1][1]) { System.out.println("Happy Alex"); return; }
        System.out.println("Poor Alex");
    }
}
