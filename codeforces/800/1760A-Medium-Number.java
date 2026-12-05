/*
 * Codeforces 1760A - Medium Number  (Rating 800)
 * https://codeforces.com/contest/1760/problem/A
 *
 * Idea: The middle value is the sum minus the maximum and the minimum.
 * Time: O(1)   Space: O(1)
 * Tags: implementation, sortings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
            int max = Math.max(a, Math.max(b, c));
            int min = Math.min(a, Math.min(b, c));
            sb.append(a + b + c - max - min).append('\n');
        }
        System.out.print(sb.toString());
    }
}
