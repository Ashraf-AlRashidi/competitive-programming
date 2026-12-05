/*
 * HackerRank - Breaking the Records  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/breaking-best-and-worst-records/problem
 *
 * Idea: Track the running best and worst and count each new record.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int best = 0, worst = 0, bestCount = 0, worstCount = 0;
        for (int i = 0; i < n; i++) {
            int s = sc.nextInt();
            if (i == 0) { best = s; worst = s; continue; }
            if (s > best) { best = s; bestCount++; }
            else if (s < worst) { worst = s; worstCount++; }
        }
        System.out.println(bestCount + " " + worstCount);
    }
}
