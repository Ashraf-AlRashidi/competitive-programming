/*
 * HackerRank - Forming a Magic Square  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/magic-square-forming/problem
 *
 * Idea: Compare the input with the eight possible 3x3 magic squares and keep the cheapest conversion.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] s = new int[9];
        for (int i = 0; i < 9; i++) s[i] = sc.nextInt();
        int[][] sq = {{8,1,6,3,5,7,4,9,2},{6,1,8,7,5,3,2,9,4},{4,9,2,3,5,7,8,1,6},{2,9,4,7,5,3,6,1,8},{6,7,2,1,5,9,8,3,4},{8,3,4,1,5,9,6,7,2},{2,7,6,9,5,1,4,3,8},{4,3,8,9,5,1,2,7,6}};
        int best = Integer.MAX_VALUE;
        for (int[] m : sq) { int c = 0; for (int i = 0; i < 9; i++) c += Math.abs(m[i] - s[i]); best = Math.min(best, c); }
        System.out.println(best);
    }
}
