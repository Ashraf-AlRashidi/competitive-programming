/*
 * Codeforces 112A - Petya and Strings  (Rating 800)
 * https://codeforces.com/contest/112/problem/A
 *
 * Idea: Lowercase both strings and compare them lexicographically.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next().toLowerCase();
        String b = sc.next().toLowerCase();
        int cmp = a.compareTo(b);
        System.out.println(cmp < 0 ? -1 : (cmp > 0 ? 1 : 0));
    }
}
