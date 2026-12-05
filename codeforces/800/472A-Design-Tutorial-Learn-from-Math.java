/*
 * Codeforces 472A - Design Tutorial: Learn from Math  (Rating 800)
 * https://codeforces.com/contest/472/problem/A
 *
 * Idea: Even n splits into 4 and n-4, odd n into 9 and n-9; both parts are composite.
 * Time: O(1)   Space: O(1)
 * Tags: math, number theory
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n % 2 == 0) {
            System.out.println(4 + " " + (n - 4));
        } else {
            System.out.println(9 + " " + (n - 9));
        }
    }
}
