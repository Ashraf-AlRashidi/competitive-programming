/*
 * Codeforces 116A - Tram  (Rating 800)
 * https://codeforces.com/contest/116/problem/A
 *
 * Idea: Keep a running passenger count and record its maximum.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cur = 0, best = 0;
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt(), b = sc.nextInt();
            cur += b - a;
            if (cur > best) best = cur;
        }
        System.out.println(best);
    }
}
