/*
 * HackerRank - Equalize the Array  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/equality-in-a-array/problem
 *
 * Idea: Delete everything except the most frequent value.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] freq = new int[101];
        for (int i = 0; i < n; i++) freq[sc.nextInt()]++;
        int max = 0;
        for (int f : freq) max = Math.max(max, f);
        System.out.println(n - max);
    }
}
