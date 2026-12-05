/*
 * HackerRank - Day of the Programmer  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/day-of-the-programmer/problem
 *
 * Idea: Apply the Julian leap rule before 1918, the Gregorian rule after, and hard-code the 1918 shift.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        if (y == 1918) { System.out.println("26.09.1918"); return; }
        boolean leap;
        if (y < 1918) leap = y % 4 == 0;
        else leap = (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
        System.out.println((leap ? "12" : "13") + ".09." + y);
    }
}
