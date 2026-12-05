/*
 * HackerRank - Sherlock and Anagrams  (Medium, Strings)
 * https://www.hackerrank.com/challenges/sherlock-and-anagrams/problem
 *
 * Idea: Key every substring by its sorted letters and count the pairs sharing a key.
 * Time: O(n^3 log n)   Space: O(n^2)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            String s = sc.next();
            Map<String, Integer> m = new HashMap<>();
            long res = 0;
            for (int i = 0; i < s.length(); i++) for (int j = i + 1; j <= s.length(); j++) {
                char[] c = s.substring(i, j).toCharArray();
                Arrays.sort(c);
                String key = new String(c);
                Integer vv = m.get(key); int v = vv == null ? 0 : vv;
                res += v;
                m.put(key, v + 1);
            }
            System.out.println(res);
        }
    }
}
