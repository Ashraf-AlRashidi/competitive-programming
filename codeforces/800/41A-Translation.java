/*
 * Codeforces 41A - Translation  (Rating 800)
 * https://codeforces.com/contest/41/problem/A
 *
 * Idea: Reverse s and compare it with t.
 * Time: O(n)   Space: O(n)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(), t = sc.next();
        System.out.println(new StringBuilder(s).reverse().toString().equals(t) ? "YES" : "NO");
    }
}
