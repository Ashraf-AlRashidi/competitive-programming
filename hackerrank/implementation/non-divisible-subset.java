/*
 * HackerRank - Non-Divisible Subset  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/non-divisible-subset/problem
 *
 * Idea: Count remainders modulo k and take the larger of each complementary pair, with at most one multiple of k.
 * Time: O(n + k)   Space: O(k)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] c = new int[k];
        for (int i = 0; i < n; i++) c[sc.nextInt() % k]++;
        int ans = Math.min(c[0], 1);
        for (int i = 1; i <= k / 2; i++) {
            if (i == k - i) ans += Math.min(c[i], 1);
            else ans += Math.max(c[i], c[k - i]);
        }
        System.out.println(ans);
    }
}
