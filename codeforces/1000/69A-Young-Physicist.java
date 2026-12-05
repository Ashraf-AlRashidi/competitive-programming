/*
 * Codeforces 69A - Young Physicist  (Rating 1000)
 * https://codeforces.com/contest/69/problem/A
 *
 * Idea: Sum each of the three coordinate columns and check that all three totals are zero.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, math
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = 0, y = 0, z = 0;
        for (int i = 0; i < n; i++) {
            x += sc.nextInt();
            y += sc.nextInt();
            z += sc.nextInt();
        }
        System.out.println(x == 0 && y == 0 && z == 0 ? "YES" : "NO");
    }
}
