/*
 * HackerRank - A Very Big Sum  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/a-very-big-sum/problem
 *
 * Idea: Accumulate the values in a long.
 * Time: O(n)   Space: O(1)
 */

import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        for (int i = 0; i < n; i++) sum += sc.nextLong();
        System.out.println(sum);
    }
}
