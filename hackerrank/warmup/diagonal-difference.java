/*
 * HackerRank - Diagonal Difference  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/diagonal-difference/problem
 *
 * Idea: Sum both diagonals in one pass and print the absolute difference.
 * Time: O(n^2)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long d1 = 0, d2 = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int v = sc.nextInt();
                if (i == j) d1 += v;
                if (i + j == n - 1) d2 += v;
            }
        }
        System.out.println(Math.abs(d1 - d2));
    }
}
