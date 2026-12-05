/*
 * Codeforces 118A - String Task  (Rating 1000)
 * https://codeforces.com/contest/118/problem/A
 *
 * Idea: Lowercase the string, drop vowels, and prefix every remaining consonant with a dot.
 * Time: O(n)   Space: O(n)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next().toLowerCase();
        StringBuilder sb = new StringBuilder();
        String vowels = "aoyeui";
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) >= 0) continue;
            sb.append('.').append(c);
        }
        System.out.println(sb.toString());
    }
}
