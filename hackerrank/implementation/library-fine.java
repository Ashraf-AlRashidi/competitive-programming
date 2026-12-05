/*
 * HackerRank - Library Fine  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/library-fine/problem
 *
 * Idea: Fine by year, then month, then day, in that order of priority.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d1 = sc.nextInt(), m1 = sc.nextInt(), y1 = sc.nextInt();
        int d2 = sc.nextInt(), m2 = sc.nextInt(), y2 = sc.nextInt();
        int fine = 0;
        if (y1 > y2) fine = 10000;
        else if (y1 == y2 && m1 > m2) fine = 500 * (m1 - m2);
        else if (y1 == y2 && m1 == m2 && d1 > d2) fine = 15 * (d1 - d2);
        System.out.println(fine);
    }
}
