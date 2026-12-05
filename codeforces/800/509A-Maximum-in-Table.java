/*
 * Codeforces 509A - Maximum in Table  (Rating 800)
 * https://codeforces.com/contest/509/problem/A
 *
 * Idea: Fill the table where each cell is the sum of the one above and the one to the left.
 * Time: O(n^2)   Space: O(n^2)
 * Tags: brute force, implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++)
            a[i][j] = (i == 0 || j == 0) ? 1 : a[i-1][j] + a[i][j-1];
        System.out.println(a[n-1][n-1]);
    }
}
