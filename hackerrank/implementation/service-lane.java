/*
 * HackerRank - Service Lane  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/service-lane/problem
 *
 * Idea: The widest vehicle that fits each segment is the minimum width along it.
 * Time: O(n*t)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), t = sc.nextInt();
        int[] w = new int[n];
        for (int i = 0; i < n; i++) w[i] = sc.nextInt();
        for (int q = 0; q < t; q++) {
            int i = sc.nextInt(), j = sc.nextInt();
            int min = Integer.MAX_VALUE;
            for (int k = i; k <= j; k++) min = Math.min(min, w[k]);
            System.out.println(min);
        }
    }
}
