/*
 * Codeforces 1915A - Odd One Out  (Rating 800)
 * https://codeforces.com/contest/1915/problem/A
 *
 * Idea: XOR the three numbers; the equal pair cancels out and leaves the odd one.
 * Time: O(1)   Space: O(1)
 * Tags: bitmasks, implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
            sb.append(a ^ b ^ c).append('\n');
        }
        System.out.print(sb.toString());
    }
}
