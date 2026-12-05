/*
 * Codeforces 1873A - Short Sort  (Rating 800)
 * https://codeforces.com/contest/1873/problem/A
 *
 * Idea: With three letters, one swap can fix exactly two misplaced positions, so at most two may differ from abc.
 * Time: O(1)   Space: O(1)
 * Tags: brute force, implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        String target = "abc";
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            int diff = 0;
            for (int j = 0; j < 3; j++) if (s.charAt(j) != target.charAt(j)) diff++;
            sb.append(diff <= 2 ? "YES" : "NO").append('\n');
        }
        System.out.print(sb.toString());
    }
}
