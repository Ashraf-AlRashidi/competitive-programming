/*
 * Codeforces 144A - Arrival of the General  (Rating 800)
 * https://codeforces.com/contest/144/problem/A
 *
 * Idea: Moves equal the index of the maximum plus n-1 minus the index of the minimum, minus one when the maximum sits to the left.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int maxIdx = 0, minIdx = 0;
        for (int i = 0; i < n; i++) if (a[i] > a[maxIdx]) maxIdx = i;
        for (int i = 0; i < n; i++) if (a[i] <= a[minIdx]) minIdx = i;
        int swaps = maxIdx + (n - 1 - minIdx);
        if (maxIdx > minIdx) swaps--;
        System.out.println(swaps);
    }
}
