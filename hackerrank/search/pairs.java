/*
 * HackerRank - Pairs  (Medium, Search)
 * https://www.hackerrank.com/challenges/pairs/problem
 *
 * Idea: Put the values in a set and count how many have x + k present.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); long k = sc.nextLong();
        Set<Long> s = new HashSet<>();
        for (int i = 0; i < n; i++) s.add(sc.nextLong());
        int c = 0;
        for (long x : s) if (s.contains(x + k)) c++;
        System.out.println(c);
    }
}
