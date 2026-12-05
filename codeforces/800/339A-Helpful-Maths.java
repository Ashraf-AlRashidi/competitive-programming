/*
 * Codeforces 339A - Helpful Maths  (Rating 800)
 * https://codeforces.com/contest/339/problem/A
 *
 * Idea: Split the sum on '+', sort the numbers and join them back with '+'.
 * Time: O(n log n)   Space: O(n)
 * Tags: greedy, implementation, sortings, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[] parts = s.split("\\+");
        Arrays.sort(parts);
        System.out.println(String.join("+", parts));
    }
}
