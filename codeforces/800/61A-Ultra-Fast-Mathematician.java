/*
 * Codeforces 61A - Ultra-Fast Mathematician  (Rating 800)
 * https://codeforces.com/contest/61/problem/A
 *
 * Idea: Bitwise XOR of the two binary strings, character by character.
 * Time: O(n)   Space: O(n)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            sb.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        System.out.println(sb.toString());
    }
}
