/*
 * Codeforces 271A - Beautiful Year  (Rating 800)
 * https://codeforces.com/contest/271/problem/A
 *
 * Idea: Increment the year and test each candidate until all four digits are distinct.
 * Time: O(k)   Space: O(1)
 * Tags: brute force
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt() + 1;
        while (true) {
            int x = y;
            boolean[] seen = new boolean[10];
            boolean ok = true;
            while (x > 0) {
                int d = x % 10;
                if (seen[d]) { ok = false; break; }
                seen[d] = true;
                x /= 10;
            }
            if (ok) break;
            y++;
        }
        System.out.println(y);
    }
}
