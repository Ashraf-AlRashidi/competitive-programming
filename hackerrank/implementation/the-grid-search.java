/*
 * HackerRank - The Grid Search  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/the-grid-search/problem
 *
 * Idea: Try every alignment of the pattern inside the grid and compare row by row.
 * Time: O(R*C*r)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int R = sc.nextInt(), C = sc.nextInt();
            String[] g = new String[R];
            for (int i = 0; i < R; i++) g[i] = sc.next();
            int r = sc.nextInt(), c = sc.nextInt();
            String[] p = new String[r];
            for (int i = 0; i < r; i++) p[i] = sc.next();
            boolean found = false;
            for (int i = 0; i + r <= R && !found; i++)
                for (int j = 0; j + c <= C && !found; j++) {
                    boolean ok = true;
                    for (int x = 0; x < r && ok; x++) if (!g[i + x].startsWith(p[x], j)) ok = false;
                    if (ok) found = true;
                }
            System.out.println(found ? "YES" : "NO");
        }
    }
}
