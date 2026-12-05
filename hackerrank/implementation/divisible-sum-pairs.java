/*
 * HackerRank - Divisible Sum Pairs  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/divisible-sum-pairs/problem
 *
 * Idea: Check every pair for a sum divisible by k.
 * Time: O(n^2)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if ((a[i] + a[j]) % k == 0) count++;
        System.out.println(count);
    }
}
