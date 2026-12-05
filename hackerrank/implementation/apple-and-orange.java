/*
 * HackerRank - Apple and Orange  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/apple-and-orange/problem
 *
 * Idea: Add the offset to each fruit and count the ones landing inside the house range.
 * Time: O(n + m)   Space: O(1)
 */

import java.util.*;

public class Solution {

    static void countApplesAndOranges(int s, int t, int a, int b, int[] apples, int[] oranges) {
        int appleCount = 0;
        for (int d : apples) {
            int pos = a + d;
            if (pos >= s && pos <= t) {
                appleCount++;
            }
        }
        int orangeCount = 0;
        for (int d : oranges) {
            int pos = b + d;
            if (pos >= s && pos <= t) {
                orangeCount++;
            }
        }
        System.out.println(appleCount);
        System.out.println(orangeCount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int t = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] apples = new int[m];
        for (int i = 0; i < m; i++) {
            apples[i] = sc.nextInt();
        }
        int[] oranges = new int[n];
        for (int i = 0; i < n; i++) {
            oranges[i] = sc.nextInt();
        }
        countApplesAndOranges(s, t, a, b, apples, oranges);
        sc.close();
    }
}
