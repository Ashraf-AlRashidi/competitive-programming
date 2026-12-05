/*
 * Codeforces 231A - Team  (Rating 800)
 * https://codeforces.com/contest/231/problem/A
 *
 * Idea: Count the rows where at least two of the three friends agree.
 * Time: O(n)   Space: O(1)
 * Tags: brute force, greedy
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), count = 0;
        for (int i = 0; i < n; i++) {
            int s = sc.nextInt() + sc.nextInt() + sc.nextInt();
            if (s >= 2) count++;
        }
        System.out.println(count);
    }
}
