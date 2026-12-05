/*
 * HackerRank - Time Conversion  (Easy, Warmup)
 * https://www.hackerrank.com/challenges/time-conversion/problem
 *
 * Idea: Add 12 hours for PM except at noon and reset 12 AM to 00.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int h = Integer.parseInt(s.substring(0, 2));
        String rest = s.substring(2, 8);
        boolean pm = s.endsWith("PM");
        if (pm && h != 12) h += 12;
        if (!pm && h == 12) h = 0;
        System.out.printf("%02d%s%n", h, rest);
    }
}
