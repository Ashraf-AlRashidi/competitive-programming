/*
 * HackerRank - Sales by Match  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/sock-merchant/problem
 *
 * Idea: Count socks by colour and add up the pairs.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Map<Integer, Integer> cnt = new HashMap<>();
        int pairs = 0;
        for (int i = 0; i < n; i++) {
            int c = sc.nextInt();
            int cur = cnt.getOrDefault(c, 0) + 1;
            if (cur == 2) { pairs++; cur = 0; }
            cnt.put(c, cur);
        }
        System.out.println(pairs);
    }
}
