/*
 * Codeforces 25A - IQ test  (Rating 1300)
 * https://codeforces.com/contest/25/problem/A
 *
 * Idea: Count evens and odds; the single one of its kind is the answer.
 * Time: O(n)   Space: O(1)
 * Tags: brute force
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int ev = 0, od = 0, ie = -1, io = -1;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (a[i] % 2 == 0) { ev++; ie = i + 1; } else { od++; io = i + 1; }
        }
        System.out.println(ev == 1 ? ie : io);
    }
}
