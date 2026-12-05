/*
 * Codeforces 581A - Vasya the Hipster  (Rating 800)
 * https://codeforces.com/contest/581/problem/A
 *
 * Idea: Wear different colours as often as the smaller pile allows, then pair the rest.
 * Time: O(1)   Space: O(1)
 * Tags: implementation, math
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        int same = Math.min(a, b);
        int left = Math.abs(a - b) / 2;
        System.out.println(same + " " + left);
    }
}
