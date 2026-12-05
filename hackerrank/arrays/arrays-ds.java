/*
 * HackerRank - Arrays - DS  (Easy, Arrays)
 * https://www.hackerrank.com/challenges/arrays-ds/problem
 *
 * Idea: Print the array from the last element to the first.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = n - 1; i >= 0; i--) {
            sb.append(a[i]);
            if (i > 0) sb.append(' ');
        }
        System.out.println(sb.toString());
    }
}
