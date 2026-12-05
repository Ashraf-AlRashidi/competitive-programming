/*
 * Codeforces 1294C - Product of Three Numbers  (Rating 1300)
 * https://codeforces.com/contest/1294/problem/C
 *
 * Idea: Greedily pull two different small factors out of n, then check the leftover is a third distinct factor > 1.
 * Time: O(sqrt n)   Space: O(1)
 * Tags: greedy, math, number theory
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long n = sc.nextLong(), a = -1, b = -1;
            for (long i = 2; i * i <= n; i++) if (n % i == 0) { a = i; n /= i; break; }
            if (a == -1) { sb.append("NO\n"); continue; }
            for (long i = a + 1; i * i <= n; i++) if (n % i == 0) { b = i; n /= i; break; }
            if (b == -1 || n <= b) sb.append("NO\n"); else sb.append("YES\n").append(a).append(" ").append(b).append(" ").append(n).append("\n");
        }
        System.out.print(sb);
    }
}
