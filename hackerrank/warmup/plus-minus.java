/*
 * HackerRank - Plus Minus  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/plus-minus/problem
 *
 * Idea: Print the fraction of positive, negative and zero values.
 * Time: O(n)   Space: O(1)
 */

import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pos = 0, neg = 0, zero = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x > 0) pos++; else if (x < 0) neg++; else zero++;
        }
        System.out.printf("%.6f%n%.6f%n%.6f%n", (double) pos / n, (double) neg / n, (double) zero / n);
    }
}
