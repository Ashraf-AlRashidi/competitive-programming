/*
 * Codeforces 189A - Cut Ribbon  (Rating 1300)
 * https://codeforces.com/contest/189/problem/A
 *
 * Idea: DP over ribbon length: dp[i] = best pieces using cuts a, b, c.
 * Time: O(n)   Space: O(n)
 * Tags: brute force, dp
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int x : new int[]{a, b, c}) if (i >= x && dp[i - x] >= 0) dp[i] = Math.max(dp[i], dp[i - x] + 1);
        }
        System.out.println(dp[n]);
    }
}
