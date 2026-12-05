/*
 * Codeforces 158A - Next Round  (Rating 800)
 * https://codeforces.com/contest/158/problem/A
 *
 * Idea: Count the scores that are at least the k-th score and positive.
 * Time: O(n)   Space: O(n)
 * Tags: *special, implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int threshold = a[k - 1];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] >= threshold && a[i] > 0) count++;
        }
        System.out.println(count);
    }
}
