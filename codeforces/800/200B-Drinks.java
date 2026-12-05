/*
 * Codeforces 200B - Drinks  (Rating 800)
 * https://codeforces.com/contest/200/problem/B
 *
 * Idea: The orange volume is the average of the given percentages.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, math
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 0; i < n; i++) sum += sc.nextDouble();
        System.out.println(sum / n);
    }
}
