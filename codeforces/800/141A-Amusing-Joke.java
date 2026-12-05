/*
 * Codeforces 141A - Amusing Joke  (Rating 800)
 * https://codeforces.com/contest/141/problem/A
 *
 * Idea: Letter counts of a + b, then subtract the letters of c; every count must end at zero.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, sortings, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next(), c = sc.next();
        int[] cnt = new int[26];
        for (char ch : (a + b).toCharArray()) cnt[ch - 'A']++;
        for (char ch : c.toCharArray()) cnt[ch - 'A']--;
        boolean ok = true;
        for (int v : cnt) if (v != 0) ok = false;
        System.out.println(ok ? "YES" : "NO");
    }
}
