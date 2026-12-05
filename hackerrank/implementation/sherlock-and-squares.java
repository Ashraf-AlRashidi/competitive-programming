/*
 * HackerRank - Sherlock and Squares  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/sherlock-and-squares/problem
 *
 * Idea: Count the perfect squares between a and b with ceil(sqrt(a)) and floor(sqrt(b)).
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (q-- > 0) {
            long a = sc.nextLong(), b = sc.nextLong();
            long lo = (long) Math.ceil(Math.sqrt(a));
            long hi = (long) Math.floor(Math.sqrt(b));
            sb.append(Math.max(0, hi - lo + 1)).append('\n');
        }
        System.out.print(sb);
    }
}
