/*
 * Codeforces 432A - Choosing Teams  (Rating 800)
 * https://codeforces.com/contest/432/problem/A
 *
 * Idea: Count participants who can still take k contests, then divide by three.
 * Time: O(n)   Space: O(1)
 * Tags: greedy, implementation, sortings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int ready = 0;
        for (int i = 0; i < n; i++) {
            int y = sc.nextInt();
            if (y + k <= 5) ready++;
        }
        System.out.println(ready / 3);
    }
}
