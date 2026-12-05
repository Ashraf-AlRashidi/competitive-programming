/*
 * Codeforces 580A - Kefa and First Steps  (Rating 900)
 * https://codeforces.com/contest/580/problem/A
 *
 * Idea: Length of the longest non-decreasing run.
 * Time: O(n)   Space: O(1)
 * Tags: brute force, dp, implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int best = 1, cur = 1, prev = sc.nextInt();
        for (int i = 1; i < n; i++) {
            int x = sc.nextInt();
            if (x >= prev) cur++; else cur = 1;
            best = Math.max(best, cur); prev = x;
        }
        System.out.println(best);
    }
}
