/*
 * HackerRank - The Love-Letter Mystery  (Easy, Strings)
 * https://www.hackerrank.com/challenges/the-love-letter-mystery/problem
 *
 * Idea: Each mirrored pair needs the absolute difference of their letters in moves.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            String s = sc.next(); int n = s.length(), c = 0;
            for (int i = 0; i < n / 2; i++) c += Math.abs(s.charAt(i) - s.charAt(n - 1 - i));
            System.out.println(c);
        }
    }
}
