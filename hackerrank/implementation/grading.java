/*
 * HackerRank - Grading Students  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/grading/problem
 *
 * Idea: Round up to the next multiple of 5 when the gap is under 3 and the grade is at least 38.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int g = sc.nextInt();
            int next = ((g / 5) + 1) * 5;
            if (g >= 38 && next - g < 3) g = next;
            sb.append(g).append('\n');
        }
        System.out.print(sb.toString());
    }
}
