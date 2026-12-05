/*
 * Codeforces 1742A - Sum  (Rating 800)
 * https://codeforces.com/contest/1742/problem/A
 *
 * Idea: Check whether any two of the three numbers add up to the third.
 * Time: O(1)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
            boolean ok = (a + b == c) || (a + c == b) || (b + c == a);
            sb.append(ok ? "YES" : "NO").append('\n');
        }
        System.out.print(sb.toString());
    }
}
