/*
 * HackerRank - Save the Prisoner!  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/save-the-prisoner/problem
 *
 * Idea: The poisoned chair is (s - 1 + (m - 1) mod n) mod n + 1.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong(), m = sc.nextLong(), s = sc.nextLong();
            long ans = ((s - 1 + (m - 1) % n) % n) + 1;
            sb.append(ans).append('\n');
        }
        System.out.print(sb.toString());
    }
}
