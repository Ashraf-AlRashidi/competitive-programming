/*
 * Codeforces 1624A - Plus One on the Subset  (Rating 800)
 * https://codeforces.com/contest/1624/problem/A
 *
 * Idea: Every element can reach the maximum, so the answer is max - min.
 * Time: O(n)   Space: O(1)
 * Tags: math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                int v = sc.nextInt();
                max = Math.max(max, v);
                min = Math.min(min, v);
            }
            sb.append(max - min).append('\n');
        }
        System.out.print(sb.toString());
    }
}
