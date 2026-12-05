/*
 * Codeforces 750A - New Year and Hurry  (Rating 800)
 * https://codeforces.com/contest/750/problem/A
 *
 * Idea: Add problems while the cumulative 5*i stays within 240 - k minutes.
 * Time: O(n)   Space: O(1)
 * Tags: binary search, brute force, implementation, math
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int timeLeft = 240 - k;
        int count = 0, spent = 0;
        for (int i = 1; i <= n; i++) {
            spent += 5 * i;
            if (spent > timeLeft) break;
            count++;
        }
        System.out.println(count);
    }
}
