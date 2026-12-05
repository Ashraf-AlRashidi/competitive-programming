/*
 * HackerRank - Making Anagrams  (Easy, Strings)
 * https://www.hackerrank.com/challenges/making-anagrams/problem
 *
 * Idea: Subtract the letter counts of the two strings; the absolute differences are the deletions.
 * Time: O(n + m)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next(); int[] f = new int[26];
        for (char ch : a.toCharArray()) f[ch - 'a']++;
        for (char ch : b.toCharArray()) f[ch - 'a']--;
        int r = 0; for (int x : f) r += Math.abs(x);
        System.out.println(r);
    }
}
