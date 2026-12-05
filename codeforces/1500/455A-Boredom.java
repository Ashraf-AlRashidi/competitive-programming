/*
 * Codeforces 455A - Boredom  (Rating 1500)
 * https://codeforces.com/contest/455/problem/A
 *
 * Idea: Bucket the values, then DP: dp[i] = max(dp[i-1], dp[i-2] + count[i] * i).
 * Time: O(n + maxA)   Space: O(maxA)
 * Tags: dp
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] c = new long[100002];
        for (int i = 0; i < n; i++) c[sc.nextInt()]++;
        long[] dp = new long[100002];
        dp[1] = c[1];
        for (int i = 2; i <= 100000; i++) dp[i] = Math.max(dp[i - 1], dp[i - 2] + c[i] * i);
        System.out.println(dp[100000]);
    }
}
