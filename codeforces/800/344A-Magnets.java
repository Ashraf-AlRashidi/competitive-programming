/*
 * Codeforces 344A - Magnets  (Rating 800)
 * https://codeforces.com/contest/344/problem/A
 *
 * Idea: Count how many times the magnet orientation changes, plus one.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int groups = 1;
        String prev = sc.next();
        for (int i = 1; i < n; i++) {
            String cur = sc.next();
            if (!cur.equals(prev)) groups++;
            prev = cur;
        }
        System.out.println(groups);
    }
}
