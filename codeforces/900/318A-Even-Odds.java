/*
 * Codeforces 318A - Even Odds  (Rating 900)
 * https://codeforces.com/contest/318/problem/A
 *
 * Idea: There are (n+1)/2 odd numbers; k in that range maps to 2k-1, otherwise to 2(k-odds).
 * Time: O(1)   Space: O(1)
 * Tags: math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), k = sc.nextLong();
        long odds = (n + 1) / 2;
        if (k <= odds) System.out.println(2 * k - 1);
        else System.out.println(2 * (k - odds));
    }
}
