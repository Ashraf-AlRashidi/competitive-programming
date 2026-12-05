/*
 * HackerRank - Repeated String  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/repeated-string/problem
 *
 * Idea: Count the a's in one copy, multiply by the number of full copies and add the remainder.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        long n = sc.nextLong();
        long countInS = 0;
        for (char c : s.toCharArray()) if (c == 'a') countInS++;
        long full = n / s.length();
        int rem = (int) (n % s.length());
        long extra = 0;
        for (int i = 0; i < rem; i++) if (s.charAt(i) == 'a') extra++;
        System.out.println(full * countInS + extra);
    }
}
