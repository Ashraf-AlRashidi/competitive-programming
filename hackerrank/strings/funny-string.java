/*
 * HackerRank - Funny String  (Easy, Strings)
 * https://www.hackerrank.com/challenges/funny-string/problem
 *
 * Idea: Compare the absolute differences of neighbours with the same differences read backwards.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next(); int n = s.length(); boolean ok = true;
            for (int i = 1; i < n; i++)
                if (Math.abs(s.charAt(i) - s.charAt(i - 1)) != Math.abs(s.charAt(n - 1 - i) - s.charAt(n - i))) { ok = false; break; }
            System.out.println(ok ? "Funny" : "Not Funny");
        }
    }
}
