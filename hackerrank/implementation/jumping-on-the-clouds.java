/*
 * HackerRank - Jumping on the Clouds  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/jumping-on-the-clouds/problem
 *
 * Idea: Always jump two clouds when the landing is safe, otherwise one.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) c[i] = sc.nextInt();
        int i = 0, jumps = 0;
        while (i < n - 1) {
            if (i + 2 < n && c[i + 2] == 0) i += 2; else i++;
            jumps++;
        }
        System.out.println(jumps);
    }
}
