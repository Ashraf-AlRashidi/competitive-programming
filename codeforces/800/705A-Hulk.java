/*
 * Codeforces 705A - Hulk  (Rating 800)
 * https://codeforces.com/contest/705/problem/A
 *
 * Idea: Build the sentence by alternating hate and love, joining the parts with that.
 * Time: O(n)   Space: O(n)
 * Tags: implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(i % 2 == 1 ? "I hate" : "I love");
            sb.append(i < n ? " that " : " it");
        }
        System.out.println(sb);
    }
}
