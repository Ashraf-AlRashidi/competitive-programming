/*
 * Codeforces 59A - Word  (Rating 800)
 * https://codeforces.com/contest/59/problem/A
 *
 * Idea: Count upper and lower case letters and convert the whole word to the winning case.
 * Time: O(n)   Space: O(n)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int up = 0, low = 0;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) up++; else low++;
        }
        System.out.println(up > low ? s.toUpperCase() : s.toLowerCase());
    }
}
