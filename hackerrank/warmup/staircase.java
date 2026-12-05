/*
 * HackerRank - Staircase  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/staircase/problem
 *
 * Idea: Print each row as n-i spaces followed by i hashes.
 * Time: O(n^2)   Space: O(1)
 */

import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            StringBuilder row = new StringBuilder();
            for (int s = 0; s < n - i; s++) row.append(' ');
            for (int h = 0; h < i; h++) row.append('#');
            System.out.println(row);
        }
    }
}
