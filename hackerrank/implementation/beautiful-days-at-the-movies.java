/*
 * HackerRank - Beautiful Days at the Movies  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/beautiful-days-at-the-movies/problem
 *
 * Idea: Count the days whose difference with their digit reversal is divisible by k.
 * Time: O((j-i)*digits)   Space: O(1)
 */

import java.util.*;

public class Solution {
    static int reverse(int x) {
        int r = 0;
        while (x > 0) { r = r * 10 + x % 10; x /= 10; }
        return r;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt(), j = sc.nextInt(), k = sc.nextInt();
        int count = 0;
        for (int d = i; d <= j; d++) {
            if (Math.abs(d - reverse(d)) % k == 0) count++;
        }
        System.out.println(count);
    }
}
