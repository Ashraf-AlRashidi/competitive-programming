/*
 * Codeforces 160A - Twins  (Rating 900)
 * https://codeforces.com/contest/160/problem/A
 *
 * Idea: Sort the coins descending and take them until the sum is more than half the total.
 * Time: O(n log n)   Space: O(n)
 * Tags: greedy, sortings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer[] a = new Integer[n];
        int total = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); total += a[i]; }
        Arrays.sort(a, Collections.reverseOrder());
        int sum = 0, count = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i];
            count++;
            if (sum * 2 > total) break;
        }
        System.out.println(count);
    }
}
