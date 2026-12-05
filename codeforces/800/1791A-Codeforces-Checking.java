/*
 * Codeforces 1791A - Codeforces Checking  (Rating 800)
 * https://codeforces.com/contest/1791/problem/A
 *
 * Idea: Check whether the character appears in the word codeforces.
 * Time: O(1)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String word = "codeforces";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            String c = sc.next();
            sb.append(word.contains(c) ? "YES" : "NO").append('\n');
        }
        System.out.print(sb.toString());
    }
}
