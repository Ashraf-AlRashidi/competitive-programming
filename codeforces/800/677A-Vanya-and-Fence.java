/*
 * Codeforces 677A - Vanya and Fence  (Rating 800)
 * https://codeforces.com/contest/677/problem/A
 *
 * Idea: Each person wider than the fence takes two units, everyone else one.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;
public class P677A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), h = sc.nextInt();
        int w = 0;
        for (int i = 0; i < n; i++) w += sc.nextInt() > h ? 2 : 1;
        System.out.println(w);
    }
}
