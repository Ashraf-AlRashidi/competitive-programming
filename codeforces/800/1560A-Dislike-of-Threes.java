/*
 * Codeforces 1560A - Dislike of Threes  (Rating 800)
 * https://codeforces.com/contest/1560/problem/A
 *
 * Idea: Walk the naturals, skipping multiples of 3 and numbers ending in 3, until the k-th one.
 * Time: O(k)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int k = sc.nextInt();
            int count = 0, x = 0;
            while (count < k) {
                x++;
                if (x % 3 != 0 && x % 10 != 3) count++;
            }
            sb.append(x).append('\n');
        }
        System.out.print(sb.toString());
    }
}
