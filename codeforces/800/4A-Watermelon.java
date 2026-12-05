/*
 * Codeforces 4A - Watermelon  (Rating 800)
 * https://codeforces.com/contest/4/problem/A
 *
 * Idea: The weight must be even and greater than two.
 * Time: O(1)   Space: O(1)
 * Tags: brute force, math
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        System.out.println(w % 2 == 0 && w > 2 ? "YES" : "NO");
    }
}
