/*
 * HackerRank - Sequence Equation  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/permutation-equation/problem
 *
 * Idea: Build the inverse permutation and apply it twice for every x.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) p[i] = sc.nextInt();
        int[] pos = new int[n + 1];
        for (int i = 1; i <= n; i++) pos[p[i]] = i;
        StringBuilder sb = new StringBuilder();
        for (int x = 1; x <= n; x++) sb.append(pos[pos[x]]).append('\n');
        System.out.print(sb.toString());
    }
}
