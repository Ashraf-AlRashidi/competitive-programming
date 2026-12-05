/*
 * Codeforces 617A - Elephant  (Rating 800)
 * https://codeforces.com/contest/617/problem/A
 *
 * Idea: Five steps at a time, so ceil(x / 5).
 * Time: O(1)   Space: O(1)
 * Tags: math
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println((x + 4) / 5);
    }
}
