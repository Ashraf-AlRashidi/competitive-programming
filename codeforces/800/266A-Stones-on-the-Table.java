/*
 * Codeforces 266A - Stones on the Table  (Rating 800)
 * https://codeforces.com/contest/266/problem/A
 *
 * Idea: Count the neighbouring pairs of equal colours; each one needs a removal.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int count = 0;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) count++;
        }
        System.out.println(count);
    }
}
