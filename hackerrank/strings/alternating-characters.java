/*
 * HackerRank - Alternating Characters   (Easy, Strings)
 * https://www.hackerrank.com/challenges/alternating-characters/problem
 *
 * Idea: Every pair of equal neighbours costs one deletion.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            String s = sc.next(); int c = 0;
            for (int i = 1; i < s.length(); i++) if (s.charAt(i) == s.charAt(i - 1)) c++;
            System.out.println(c);
        }
    }
}
