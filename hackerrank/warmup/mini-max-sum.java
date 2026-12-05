/*
 * HackerRank - Mini-Max Sum  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/mini-max-sum/problem
 *
 * Idea: The four smallest sum to total minus the maximum, the four largest to total minus the minimum.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long sum = 0, max = Long.MIN_VALUE, min = Long.MAX_VALUE;
        for (int i = 0; i < 5; i++) {
            long v = sc.nextLong();
            sum += v;
            max = Math.max(max, v);
            min = Math.min(min, v);
        }
        System.out.println((sum - max) + " " + (sum - min));
    }
}
