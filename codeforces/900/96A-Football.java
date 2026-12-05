/*
 * Codeforces 96A - Football  (Rating 900)
 * https://codeforces.com/contest/96/problem/A
 *
 * Idea: Dangerous when seven players of the same team stand in a row.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(s.contains("0000000") || s.contains("1111111") ? "YES" : "NO");
    }
}
