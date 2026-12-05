/*
 * Codeforces 520A - Pangram  (Rating 800)
 * https://codeforces.com/contest/520/problem/A
 *
 * Idea: Lowercase the string and check that all 26 letters appear.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); String s = sc.next().toLowerCase();
        boolean[] seen = new boolean[26]; int c = 0;
        for (char ch : s.toCharArray()) if (!seen[ch - 'a']) { seen[ch - 'a'] = true; c++; }
        System.out.println(c == 26 ? "YES" : "NO");
    }
}
