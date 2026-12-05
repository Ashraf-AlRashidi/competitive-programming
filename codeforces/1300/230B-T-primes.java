/*
 * Codeforces 230B - T-primes  (Rating 1300)
 * https://codeforces.com/contest/230/problem/B
 *
 * Idea: Sieve primes up to 10^6, then a number is a T-prime iff it is a perfect square with a prime root.
 * Time: O(N log log N + n)   Space: O(N)
 * Tags: binary search, implementation, math, number theory
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int N = 1000001;
        boolean[] comp = new boolean[N];
        comp[0] = comp[1] = true;
        for (int i = 2; (long) i * i < N; i++) if (!comp[i]) for (int j = i * i; j < N; j += i) comp[j] = true;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            long r = (long) Math.sqrt((double) x);
            while (r * r > x) r--;
            while ((r + 1) * (r + 1) <= x) r++;
            sb.append(r * r == x && !comp[(int) r] ? "YES\n" : "NO\n");
        }
        System.out.print(sb);
    }
}
