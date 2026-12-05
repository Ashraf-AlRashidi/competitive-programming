/*
 * Codeforces 427A - Police Recruits  (Rating 800)
 * https://codeforces.com/contest/427/problem/A
 *
 * Idea: Track available officers; a crime with none available is left untreated.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int officers = 0, untreated = 0;
        for (int i = 0; i < n; i++) {
            int e = sc.nextInt();
            if (e == -1) {
                if (officers > 0) officers--; else untreated++;
            } else {
                officers += e;
            }
        }
        System.out.println(untreated);
    }
}
