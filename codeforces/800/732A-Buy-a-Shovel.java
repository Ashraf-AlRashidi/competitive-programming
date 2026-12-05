/*
 * Codeforces 732A - Buy a Shovel  (Rating 800)
 * https://codeforces.com/contest/732/problem/A
 *
 * Idea: Try shovels one by one until the price ends in 0 or in r.
 * Time: O(10)   Space: O(1)
 * Tags: brute force, constructive algorithms, implementation, math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt(), r = sc.nextInt();
        for (int n = 1; n <= 10; n++) {
            int cost = n * k;
            if (cost % 10 == 0 || cost % 10 == r) {
                System.out.println(n);
                return;
            }
        }
    }
}
