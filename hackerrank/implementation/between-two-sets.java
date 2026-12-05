/*
 * HackerRank - Between Two Sets  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/between-two-sets/problem
 *
 * Idea: Test every candidate up to 100: it must be a multiple of all of a and divide all of b.
 * Time: O(100*(n+m))   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] a = new int[n], b = new int[m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        int count = 0;
        for (int x = 1; x <= 100; x++) {
            boolean ok = true;
            for (int v : a) if (x % v != 0) { ok = false; break; }
            if (ok) for (int v : b) if (v % x != 0) { ok = false; break; }
            if (ok) count++;
        }
        System.out.println(count);
    }
}
