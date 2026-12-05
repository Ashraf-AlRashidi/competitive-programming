/*
 * HackerRank - Organizing Containers of Balls  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/organizing-containers-of-balls/problem
 *
 * Idea: Sort the row sums and the column sums; a solution exists only when the two multisets match.
 * Time: O(n^2)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while (q-- > 0) {
            int n = sc.nextInt();
            long[] row = new long[n], col = new long[n];
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { int x = sc.nextInt(); row[i] += x; col[j] += x; }
            Arrays.sort(row); Arrays.sort(col);
            System.out.println(Arrays.equals(row, col) ? "Possible" : "Impossible");
        }
    }
}
