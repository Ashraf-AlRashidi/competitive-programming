/*
 * HackerRank - Birthday Cake Candles  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/birthday-cake-candles/problem
 *
 * Idea: Count how often the tallest candle appears.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = 0, count = 0;
        for (int i = 0; i < n; i++) {
            int h = sc.nextInt();
            if (h > max) { max = h; count = 1; }
            else if (h == max) count++;
        }
        System.out.println(count);
    }
}
