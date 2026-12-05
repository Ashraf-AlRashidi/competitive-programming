/*
 * Codeforces 1367A - Short Substrings  (Rating 800)
 * https://codeforces.com/contest/1367/problem/A
 *
 * Idea: Take every second character of b and append the final one.
 * Time: O(n)   Space: O(n)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) {
            String b = sc.next();
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < b.length(); j += 2) sb.append(b.charAt(j));
            sb.append(b.charAt(b.length() - 1));
            out.append(sb).append('\n');
        }
        System.out.print(out.toString());
    }
}
