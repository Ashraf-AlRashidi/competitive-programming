/*
 * Codeforces 268A - Games  (Rating 800)
 * https://codeforces.com/contest/268/problem/A
 *
 * Idea: For every pair of teams check whether one's home colour equals the other's away colour.
 * Time: O(n^2)   Space: O(n)
 * Tags: brute force
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] home = new int[n], away = new int[n];
        for (int i = 0; i < n; i++) {
            home[i] = sc.nextInt();
            away[i] = sc.nextInt();
        }
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (i != j && home[i] == away[j]) count++;
        System.out.println(count);
    }
}
