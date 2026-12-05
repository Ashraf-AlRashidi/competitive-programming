/*
 * Codeforces 703A - Mishka and Game  (Rating 800)
 * https://codeforces.com/contest/703/problem/A
 *
 * Idea: Count the rounds won by each player and compare.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mishka = 0, chris = 0;
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt(), c = sc.nextInt();
            if (m > c) mishka++;
            else if (c > m) chris++;
        }
        if (mishka > chris) System.out.println("Mishka");
        else if (chris > mishka) System.out.println("Chris");
        else System.out.println("Friendship is magic!^^");
    }
}
