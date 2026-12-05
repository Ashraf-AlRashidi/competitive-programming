/*
 * HackerRank - Utopian Tree  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/utopian-tree/problem
 *
 * Idea: Odd cycles double the height and even cycles add one.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int h = 1;
            for (int c = 1; c <= n; c++) {
                if (c % 2 == 1) h *= 2; else h += 1;
            }
            sb.append(h).append('\n');
        }
        System.out.print(sb.toString());
    }
}
