/*
 * Codeforces 467A - George and Accommodation  (Rating 800)
 * https://codeforces.com/contest/467/problem/A
 *
 * Idea: Count the rooms with at least two free places.
 * Time: O(n)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++) {
            int p = sc.nextInt(), q = sc.nextInt();
            if (q - p >= 2) count++;
        }
        System.out.println(count);
    }
}
