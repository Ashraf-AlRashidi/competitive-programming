/*
 * HackerRank - Left Rotation  (Easy, Arrays)
 * https://www.hackerrank.com/challenges/array-left-rotation/problem
 *
 * Idea: A left rotation by d just prints a[(i + d) % n].
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), d = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(a[(i + d) % n]);
            if (i < n - 1) sb.append(' ');
        }
        System.out.println(sb.toString());
    }
}
