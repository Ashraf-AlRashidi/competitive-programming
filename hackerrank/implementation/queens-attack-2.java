/*
 * HackerRank - Queen's Attack II  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/queens-attack-2/problem
 *
 * Idea: Walk each of the eight directions from the queen until the board edge or an obstacle.
 * Time: O(k + n)   Space: O(k)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int rq = sc.nextInt(), cq = sc.nextInt();
        Set<Long> ob = new HashSet<>();
        for (int i = 0; i < k; i++) { long r = sc.nextInt(), c = sc.nextInt(); ob.add(r * 100000L + c); }
        int[] dr = {1,1,1,0,0,-1,-1,-1}, dc = {-1,0,1,-1,1,-1,0,1};
        long total = 0;
        for (int d = 0; d < 8; d++) {
            int r = rq + dr[d], c = cq + dc[d];
            while (r >= 1 && r <= n && c >= 1 && c <= n && !ob.contains(r * 100000L + c)) { total++; r += dr[d]; c += dc[d]; }
        }
        System.out.println(total);
    }
}
