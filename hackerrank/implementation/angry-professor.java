/*
 * HackerRank - Angry Professor  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/angry-professor/problem
 *
 * Idea: Count arrivals at or before zero and compare with the threshold.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt(), k = sc.nextInt();
            int onTime = 0;
            for (int j = 0; j < n; j++) if (sc.nextInt() <= 0) onTime++;
            sb.append(onTime < k ? "YES" : "NO").append('\n');
        }
        System.out.print(sb.toString());
    }
}
