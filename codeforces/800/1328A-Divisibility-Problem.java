/*
 * Codeforces 1328A - Divisibility Problem  (Rating 800)
 * https://codeforces.com/contest/1328/problem/A
 *
 * Idea: (b - a % b) % b moves give the next multiple of b.
 * Time: O(1)   Space: O(1)
 * Tags: math
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long a = sc.nextLong(), b = sc.nextLong();
            sb.append((b - a % b) % b).append('\n');
        }
        System.out.print(sb);
    }
}
