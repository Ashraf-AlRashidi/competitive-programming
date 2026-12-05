/*
 * HackerRank - Pangrams  (Easy, Strings)
 * https://www.hackerrank.com/challenges/pangrams/problem
 *
 * Idea: Lowercase the sentence and check that all 26 letters appear.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase(); boolean[] seen = new boolean[26]; int c = 0;
        for (char ch : s.toCharArray()) if (ch >= 'a' && ch <= 'z' && !seen[ch - 'a']) { seen[ch - 'a'] = true; c++; }
        System.out.println(c == 26 ? "pangram" : "not pangram");
    }
}
