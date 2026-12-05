/*
 * Codeforces 1352C - K-th Not Divisible by n  (Rating 1200)
 * https://codeforces.com/contest/1352/problem/C
 *
 * Idea: Skip the multiples of n with k + (k - 1) / (n - 1); no simulation needed.
 * Time: O(1)   Space: O(1)
 * Tags: binary search, math
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long n = sc.nextLong(), k = sc.nextLong();
            sb.append(k + (k - 1) / (n - 1)).append("\n");
        }
        System.out.print(sb);
    }
}
