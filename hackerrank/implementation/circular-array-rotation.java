/*
 * HackerRank - Circular Array Rotation  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/circular-array-rotation/problem
 *
 * Idea: After k right rotations the element at index i sits at (i - k mod n).
 * Time: O(n + q)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt(), q = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int shift = k % n;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int idx = sc.nextInt();
            sb.append(a[(idx - shift + n) % n]).append('\n');
        }
        System.out.print(sb.toString());
    }
}
