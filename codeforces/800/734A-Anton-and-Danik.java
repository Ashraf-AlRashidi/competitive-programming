/*
 * Codeforces 734A - Anton and Danik  (Rating 800)
 * https://codeforces.com/contest/734/problem/A
 *
 * Idea: Count the games Anton won and compare with Danik's.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); String s = sc.next(); int a = 0;
        for (char c : s.toCharArray()) if (c == 'A') a++;
        int d = n - a;
        System.out.println(a > d ? "Anton" : (d > a ? "Danik" : "Friendship"));
    }
}
