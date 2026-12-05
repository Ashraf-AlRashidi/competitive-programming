/*
 * Codeforces 50A - Domino piling  (Rating 800)
 * https://codeforces.com/contest/50/problem/A
 *
 * Idea: Two cells per domino, so the answer is m * n / 2.
 * Time: O(1)   Space: O(1)
 * Tags: greedy, math
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        System.out.println(m * n / 2);
    }
}
