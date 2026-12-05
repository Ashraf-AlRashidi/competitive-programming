/*
 * Codeforces 379A - New Year Candles  (Rating 1000)
 * https://codeforces.com/contest/379/problem/A
 *
 * Idea: Simulate: every b burnt candles give one new one; keep the leftover remainder and repeat.
 * Time: O(log_b a)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;
public class P379A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        int ans = a, left = a;
        while (left >= b) {
            int nw = left / b;
            ans += nw;
            left = left % b + nw;
        }
        System.out.println(ans);
    }
}
