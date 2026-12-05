/*
 * HackerRank - Sherlock and the Valid String  (Medium, Strings)
 * https://www.hackerrank.com/challenges/sherlock-and-valid-string/problem
 *
 * Idea: Look at the frequency of frequencies: valid when all counts are equal, or one count can be lowered or removed to make them equal.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] f = new int[26];
        for (char ch : s.toCharArray()) f[ch - 'a']++;
        TreeMap<Integer, Integer> m = new TreeMap<>();
        for (int x : f) if (x > 0) m.put(x, m.containsKey(x) ? m.get(x) + 1 : 1);
        boolean ok;
        if (m.size() == 1) ok = true;
        else if (m.size() == 2) {
            int lo = m.firstKey(), hi = m.lastKey();
            ok = (hi - lo == 1 && m.get(hi) == 1) || (lo == 1 && m.get(lo) == 1);
        } else ok = false;
        System.out.println(ok ? "YES" : "NO");
    }
}
