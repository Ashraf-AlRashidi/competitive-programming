/*
 * HackerRank - Encryption  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/encryption/problem
 *
 * Idea: Lay the letters into a rows x cols grid and read them column by column.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int L = s.length();
        int rows = (int) Math.floor(Math.sqrt(L)), cols = (int) Math.ceil(Math.sqrt(L));
        if (rows * cols < L) rows++;
        StringBuilder sb = new StringBuilder();
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) { int idx = r * cols + c; if (idx < L) sb.append(s.charAt(idx)); }
            if (c < cols - 1) sb.append(' ');
        }
        System.out.println(sb);
    }
}
