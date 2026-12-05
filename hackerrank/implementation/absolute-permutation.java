/*
 * HackerRank - Absolute Permutation  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/absolute-permutation/problem
 *
 * Idea: Impossible unless k is 0 or n is divisible by 2k; then add k in even blocks and subtract it in odd blocks.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt(), k = sc.nextInt();
            if (k == 0) { StringBuilder sb = new StringBuilder(); for (int i = 1; i <= n; i++) sb.append(i).append(i < n ? " " : ""); System.out.println(sb); continue; }
            if (n % (2 * k) != 0) { System.out.println(-1); continue; }
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= n; i++) { int blk = (i - 1) / k; int v = blk % 2 == 0 ? i + k : i - k; sb.append(v).append(i < n ? " " : ""); }
            System.out.println(sb);
        }
    }
}
