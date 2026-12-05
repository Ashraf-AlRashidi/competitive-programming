/*
 * HackerRank - Two Strings  (Easy, Strings)
 * https://www.hackerrank.com/challenges/two-strings/problem
 *
 * Idea: The answer is YES as soon as the two strings share any letter.
 * Time: O(26*(n+m))   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            String a = sc.next(), b = sc.next(); boolean ok = false;
            for (char ch = 'a'; ch <= 'z'; ch++) if (a.indexOf(ch) >= 0 && b.indexOf(ch) >= 0) { ok = true; break; }
            System.out.println(ok ? "YES" : "NO");
        }
    }
}
