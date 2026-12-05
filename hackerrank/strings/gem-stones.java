/*
 * HackerRank - Gemstones  (Easy, Strings)
 * https://www.hackerrank.com/challenges/gem-stones/problem
 *
 * Idea: Count in how many strings each letter appears; letters in every string are the gems.
 * Time: O(total)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] cnt = new int[26];
        for (int i = 0; i < n; i++) {
            String s = sc.next(); boolean[] seen = new boolean[26];
            for (char ch : s.toCharArray()) if (!seen[ch - 'a']) { seen[ch - 'a'] = true; cnt[ch - 'a']++; }
        }
        int r = 0; for (int x : cnt) if (x == n) r++;
        System.out.println(r);
    }
}
