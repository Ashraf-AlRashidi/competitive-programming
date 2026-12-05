/*
 * Codeforces 466A - Cheap Travel  (Rating 1200)
 * https://codeforces.com/contest/466/problem/A
 *
 * Idea: Take the cheapest mix of single rides, m-ride tickets and one extra m-ticket for the remainder.
 * Time: O(1)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a = sc.nextInt(), b = sc.nextInt();
        int ans = Math.min(n * a, (n / m) * b + Math.min((n % m) * a, b));
        ans = Math.min(ans, ((n + m - 1) / m) * b);
        System.out.println(ans);
    }
}
