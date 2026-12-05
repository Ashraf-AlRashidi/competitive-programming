/*
 * Codeforces 546A - Soldier and Bananas  (Rating 800)
 * https://codeforces.com/contest/546/problem/A
 *
 * Idea: The total cost is k * w * (w + 1) / 2; borrow whatever exceeds n.
 * Time: O(1)   Space: O(1)
 * Tags: brute force, implementation, math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long k = sc.nextLong(), n = sc.nextLong(), w = sc.nextLong();
        long cost = k * w * (w + 1) / 2;
        System.out.println(Math.max(0, cost - n));
    }
}
