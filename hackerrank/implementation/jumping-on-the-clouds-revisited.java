/*
 * HackerRank - Jumping on the Clouds: Revisited  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/jumping-on-the-clouds-revisited/problem
 *
 * Idea: Walk k clouds at a time until back at the start, paying 1 energy per jump and 2 more on a thundercloud.
 * Time: O(n/k)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) c[i] = sc.nextInt();
        int energy = 100, pos = 0;
        do {
            pos = (pos + k) % n;
            energy -= 1 + (c[pos] == 1 ? 2 : 0);
        } while (pos != 0);
        System.out.println(energy);
    }
}
