/*
 * HackerRank - HackerRank in a String!  (Easy, Strings)
 * https://www.hackerrank.com/challenges/hackerrank-in-a-string/problem
 *
 * Idea: Greedily match the letters of hackerrank as a subsequence of the string.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt(); String t = "hackerrank";
        while (q-- > 0) {
            String s = sc.next(); int j = 0;
            for (int i = 0; i < s.length() && j < t.length(); i++) if (s.charAt(i) == t.charAt(j)) j++;
            System.out.println(j == t.length() ? "YES" : "NO");
        }
    }
}
