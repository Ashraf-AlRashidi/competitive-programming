/*
 * Codeforces 133A - HQ9+  (Rating 900)
 * https://codeforces.com/contest/133/problem/A
 *
 * Idea: The program prints if the string contains H, Q or 9.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        boolean ok = false;
        for (char c : s.toCharArray()) {
            if (c == 'H' || c == 'Q' || c == '9') ok = true;
        }
        System.out.println(ok ? "YES" : "NO");
    }
}
