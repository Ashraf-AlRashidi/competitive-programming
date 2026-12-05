/*
 * Codeforces 281A - Word Capitalization  (Rating 800)
 * https://codeforces.com/contest/281/problem/A
 *
 * Idea: Uppercase the first character and keep the rest.
 * Time: O(n)   Space: O(n)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(Character.toUpperCase(s.charAt(0)) + s.substring(1));
    }
}
