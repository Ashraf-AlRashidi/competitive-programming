/*
 * Codeforces 4C - Registration System  (Rating 1300)
 * https://codeforces.com/contest/4/problem/C
 *
 * Idea: Hash map from name to how many times it was taken; a repeat gets the name with its count appended.
 * Time: O(n)   Space: O(n)
 * Tags: data structures, hashing, implementation
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Map<String, Integer> m = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            Integer c = m.get(s);
            if (c == null) { m.put(s, 0); sb.append("OK\n"); }
            else { c++; m.put(s, c); sb.append(s).append(c).append("\n"); }
        }
        System.out.print(sb);
    }
}
