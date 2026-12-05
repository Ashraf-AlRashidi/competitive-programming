/*
 * HackerRank - Find Digits  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/find-digits/problem
 *
 * Idea: Count the non-zero digits that divide the number.
 * Time: O(digits)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int x = n, count = 0;
            while (x > 0) {
                int d = x % 10;
                if (d != 0 && n % d == 0) count++;
                x /= 10;
            }
            sb.append(count).append('\n');
        }
        System.out.print(sb.toString());
    }
}
