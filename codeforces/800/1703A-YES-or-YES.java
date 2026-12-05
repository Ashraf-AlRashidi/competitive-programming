/*
 * Codeforces 1703A - YES or YES?  (Rating 800)
 * https://codeforces.com/contest/1703/problem/A
 *
 * Idea: Case-insensitive comparison with yes.
 * Time: O(1)   Space: O(1)
 * Tags: brute force, implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            sb.append(s.equalsIgnoreCase("yes") ? "YES" : "NO").append('\n');
        }
        System.out.print(sb.toString());
    }
}
