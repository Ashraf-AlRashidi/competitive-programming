/*
 * Codeforces 514A - Chewbaсca and Number  (Rating 1200)
 * https://codeforces.com/contest/514/problem/A
 *
 * Idea: Replace each digit d by min(d, 9 - d), keeping the leading digit non-zero.
 * Time: O(digits)   Space: O(digits)
 * Tags: greedy, implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] s = sc.next().toCharArray();
        for (int i = 0; i < s.length; i++) {
            int d = s[i] - '0';
            if (9 - d < d && !(i == 0 && 9 - d == 0)) s[i] = (char) ('0' + 9 - d);
        }
        System.out.println(new String(s));
    }
}
