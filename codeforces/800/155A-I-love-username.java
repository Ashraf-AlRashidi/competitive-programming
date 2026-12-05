/*
 * Codeforces 155A - I_love_\%username\%  (Rating 800)
 * https://codeforces.com/contest/155/problem/A
 *
 * Idea: Count the scores that beat the running best or worst.
 * Time: O(n)   Space: O(1)
 * Tags: brute force
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int best = 0, worst = 0, count = 0;
        for (int i = 0; i < n; i++) {
            int s = sc.nextInt();
            if (i == 0) { best = s; worst = s; continue; }
            if (s > best) { best = s; count++; }
            else if (s < worst) { worst = s; count++; }
        }
        System.out.println(count);
    }
}
