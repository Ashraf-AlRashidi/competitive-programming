/*
 * Codeforces 282A - Bit++  (Rating 800)
 * https://codeforces.com/contest/282/problem/A
 *
 * Idea: Each statement is either an increment or a decrement; count both.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), x = 0;
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            if (s.contains("++")) x++; else x--;
        }
        System.out.println(x);
    }
}
