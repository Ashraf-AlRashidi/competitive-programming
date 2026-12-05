/*
 * HackerRank - 3D Surface Area  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/3d-surface-area/problem
 *
 * Idea: Each cell contributes 2 for top and bottom plus the positive height difference with each neighbour.
 * Time: O(H*W)   Space: O(H*W)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int H = sc.nextInt(), W = sc.nextInt();
        int[][] a = new int[H + 2][W + 2];
        for (int i = 1; i <= H; i++) for (int j = 1; j <= W; j++) a[i][j] = sc.nextInt();
        long area = 0;
        for (int i = 1; i <= H; i++) for (int j = 1; j <= W; j++) {
            if (a[i][j] > 0) area += 2;
            area += Math.max(0, a[i][j] - a[i - 1][j]) + Math.max(0, a[i][j] - a[i + 1][j]) + Math.max(0, a[i][j] - a[i][j - 1]) + Math.max(0, a[i][j] - a[i][j + 1]);
        }
        System.out.println(area);
    }
}
