/*
 * HackerRank - 2D Array - DS  (Easy, Arrays)
 * https://www.hackerrank.com/challenges/2d-array/problem
 *
 * Idea: Sum every 7-cell hourglass in the 6x6 grid and keep the largest.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[6][6];
        for (int i = 0; i < 6; i++)
            for (int j = 0; j < 6; j++)
                a[i][j] = sc.nextInt();
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int s = a[i][j] + a[i][j+1] + a[i][j+2]
                      + a[i+1][j+1]
                      + a[i+2][j] + a[i+2][j+1] + a[i+2][j+2];
                if (s > best) best = s;
            }
        }
        System.out.println(best);
    }
}
