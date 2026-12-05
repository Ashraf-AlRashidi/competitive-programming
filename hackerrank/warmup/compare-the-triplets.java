/*
 * HackerRank - Compare the Triplets  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/compare-the-triplets/problem
 *
 * Idea: Compare the three positions and count the wins.
 * Time: O(1)   Space: O(1)
 */

import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[3], b = new int[3];
        for (int i = 0; i < 3; i++) a[i] = sc.nextInt();
        for (int i = 0; i < 3; i++) b[i] = sc.nextInt();
        int alice = 0, bob = 0;
        for (int i = 0; i < 3; i++) {
            if (a[i] > b[i]) alice++;
            else if (a[i] < b[i]) bob++;
        }
        System.out.println(alice + " " + bob);
    }
}
