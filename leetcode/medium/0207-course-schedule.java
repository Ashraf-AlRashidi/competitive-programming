/*
 * LeetCode 207. Course Schedule  (Medium)
 * https://leetcode.com/problems/course-schedule/
 *
 * Idea: Kahn's topological sort: repeatedly remove courses with no remaining prerequisites.
 * Time: O(V + E)   Space: O(V + E)
 */

import java.util.*;
class Solution {
    public boolean canFinish(int n, int[][] pre) {
        List<List<Integer>> g = new ArrayList<>();
        int[] deg = new int[n];
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] p : pre) { g.get(p[1]).add(p[0]); deg[p[0]]++; }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (deg[i] == 0) q.add(i);
        int seen = 0;
        while (!q.isEmpty()) {
            int u = q.poll(); seen++;
            for (int v : g.get(u)) if (--deg[v] == 0) q.add(v);
        }
        return seen == n;
    }
}
