/*
 * HackerRank - Electronics Shop  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/electronics-shop/problem
 *
 * Idea: Try every keyboard and drive pair and keep the most expensive one within budget.
 * Time: O(n*m)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt(), n = sc.nextInt(), m = sc.nextInt();
        int[] k = new int[n], d = new int[m];
        for (int i = 0; i < n; i++) k[i] = sc.nextInt();
        for (int i = 0; i < m; i++) d[i] = sc.nextInt();
        int best = -1;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (k[i] + d[j] <= b && k[i] + d[j] > best) best = k[i] + d[j];
        System.out.println(best);
    }
}
