/*
 * HackerRank - The Hurdle Race  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/the-hurdle-race/problem
 *
 * Idea: The potion only has to cover the tallest hurdle above the current jump.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int max = 0;
        for (int i = 0; i < n; i++) max = Math.max(max, sc.nextInt());
        System.out.println(Math.max(0, max - k));
    }
}
