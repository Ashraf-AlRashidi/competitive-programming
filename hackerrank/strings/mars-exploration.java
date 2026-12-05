/*
 * HackerRank - Mars Exploration  (Easy, Strings)
 * https://www.hackerrank.com/challenges/mars-exploration/problem
 *
 * Idea: Compare every character with the repeating pattern SOS.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(); int c = 0; String p = "SOS";
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) != p.charAt(i % 3)) c++;
        System.out.println(c);
    }
}
