/*
 * HackerRank - Climbing the Leaderboard  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/climbing-the-leaderboard/problem
 *
 * Idea: Remove duplicate ranks, then walk the pointer down as each new score is ranked.
 * Time: O(n + m)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] r = new int[n]; int k = 0;
        for (int i = 0; i < n; i++) { int x = sc.nextInt(); if (k == 0 || r[k - 1] != x) r[k++] = x; }
        int m = sc.nextInt();
        int p = k - 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            while (p >= 0 && a >= r[p]) p--;
            sb.append(p + 2).append("\n");
        }
        System.out.print(sb);
    }
}
