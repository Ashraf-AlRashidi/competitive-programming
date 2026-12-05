/*
 * HackerRank - CamelCase  (Easy, Strings)
 * https://www.hackerrank.com/challenges/camelcase/problem
 *
 * Idea: One word plus every uppercase letter.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int words = 1;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) words++;
        }
        System.out.println(words);
    }
}
