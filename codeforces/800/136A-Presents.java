/*
 * Codeforces 136A - Presents  (Rating 800)
 * https://codeforces.com/contest/136/problem/A
 *
 * Idea: Invert the permutation: res[given] = position.
 * Time: O(n)   Space: O(n)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] res = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int p = sc.nextInt();
            res[p] = i;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(' ');
            sb.append(res[i]);
        }
        System.out.println(sb.toString());
    }
}
