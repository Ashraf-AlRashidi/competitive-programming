/*
 * HackerRank - Minimum Distances  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/minimum-distances/problem
 *
 * Idea: Remember the last index of each value and keep the smallest gap between repeats.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Map<Integer, Integer> last = new HashMap<>();
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            Integer prev = last.get(a[i]);
            if (prev != null) best = Math.min(best, i - prev);
            last.put(a[i], i);
        }
        System.out.println(best == Integer.MAX_VALUE ? -1 : best);
    }
}
