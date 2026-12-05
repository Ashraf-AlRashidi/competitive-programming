/*
 * Codeforces 977A - Wrong Subtraction  (Rating 800)
 * https://codeforces.com/contest/977/problem/A
 *
 * Idea: Repeat k times: divide by 10 when the number ends in 0, otherwise subtract one.
 * Time: O(k)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        for (int i = 0; i < k; i++) { if (n % 10 == 0) n /= 10; else n--; }
        System.out.println(n);
    }
}
