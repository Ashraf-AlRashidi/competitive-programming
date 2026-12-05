/*
 * HackerRank - Append and Delete  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/append-and-delete/problem
 *
 * Idea: Find the longest common prefix; the leftover edits must fit k with the right parity, or k may wipe the whole string.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(), t = sc.nextLine();
        int k = Integer.parseInt(sc.nextLine().trim());
        int common = 0;
        int limit = Math.min(s.length(), t.length());
        while (common < limit && s.charAt(common) == t.charAt(common)) common++;
        int ops = (s.length() - common) + (t.length() - common);
        boolean ok;
        if (k >= s.length() + t.length()) ok = true;
        else ok = k >= ops && (k - ops) % 2 == 0;
        System.out.println(ok ? "Yes" : "No");
    }
}
