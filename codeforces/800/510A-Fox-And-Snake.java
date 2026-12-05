/*
 * Codeforces 510A - Fox And Snake  (Rating 800)
 * https://codeforces.com/contest/510/problem/A
 *
 * Idea: Print full rows on odd lines and alternate right/left columns for the rows in between.
 * Time: O(n*m)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;
public class P510A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        StringBuilder full = new StringBuilder(), left = new StringBuilder("#"), right = new StringBuilder();
        for (int i = 0; i < m; i++) { full.append('#'); right.append(i == m - 1 ? '#' : '.'); if (i > 0) left.append('.'); }
        for (int r = 1; r <= n; r++) {
            if (r % 2 == 1) System.out.println(full);
            else if (r % 4 == 2) System.out.println(right);
            else System.out.println(left);
        }
    }
}
