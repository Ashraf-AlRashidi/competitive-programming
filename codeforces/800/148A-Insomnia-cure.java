/*
 * Codeforces 148A - Insomnia cure  (Rating 800)
 * https://codeforces.com/contest/148/problem/A
 *
 * Idea: Count the numbers up to d divisible by at least one of k, l, m, n.
 * Time: O(d)   Space: O(1)
 * Tags: constructive algorithms, implementation, math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt(), l = sc.nextInt(), m = sc.nextInt(), n = sc.nextInt(), d = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= d; i++) {
            if (i % k == 0 || i % l == 0 || i % m == 0 || i % n == 0) count++;
        }
        System.out.println(count);
    }
}
