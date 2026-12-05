/*
 * HackerRank - Larry's Array  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/larrys-array/problem
 *
 * Idea: A three-element rotation changes the inversion count by an even number, so the array is sortable exactly when the inversions are even.
 * Time: O(n^2)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            int inv = 0;
            for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (a[i] > a[j]) inv++;
            System.out.println(inv % 2 == 0 ? "YES" : "NO");
        }
    }
}
