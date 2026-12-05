/*
 * Codeforces 337A - Puzzles  (Rating 900)
 * https://codeforces.com/contest/337/problem/A
 *
 * Idea: Sort the puzzle sizes and take the smallest difference over any window of n.
 * Time: O(m log m)   Space: O(m)
 * Tags: greedy
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(); int[] f = new int[m];
        for (int i = 0; i < m; i++) f[i] = sc.nextInt();
        Arrays.sort(f); int best = Integer.MAX_VALUE;
        for (int i = 0; i + n - 1 < m; i++) best = Math.min(best, f[i+n-1] - f[i]);
        System.out.println(best);
    }
}
