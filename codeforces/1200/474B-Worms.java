/*
 * Codeforces 474B - Worms  (Rating 1200)
 * https://codeforces.com/contest/474/problem/B
 *
 * Idea: Prefix sums of the pile sizes, then a binary search per query to find the pile holding that worm.
 * Time: O(n + m log n)   Space: O(n)
 * Tags: binary search, implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] pre = new int[n + 1];
        for (int i = 1; i <= n; i++) pre[i] = pre[i - 1] + sc.nextInt();
        int m = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (m-- > 0) {
            int q = sc.nextInt();
            int lo = 1, hi = n;
            while (lo < hi) { int mid = (lo + hi) / 2; if (pre[mid] >= q) hi = mid; else lo = mid + 1; }
            sb.append(lo).append("\n");
        }
        System.out.print(sb);
    }
}
