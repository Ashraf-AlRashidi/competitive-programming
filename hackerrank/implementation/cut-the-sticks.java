/*
 * HackerRank - Cut the sticks  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/cut-the-sticks/problem
 *
 * Idea: Sort the sticks and print the number still standing at each distinct length.
 * Time: O(n log n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        int i = 0;
        while (i < n) {
            System.out.println(n - i);
            int min = a[i];
            while (i < n && a[i] == min) i++;
        }
    }
}
