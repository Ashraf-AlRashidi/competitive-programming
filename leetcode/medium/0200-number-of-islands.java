/*
 * LeetCode 200. Number of Islands  (Medium)
 * https://leetcode.com/problems/number-of-islands/
 *
 * Idea: Every unvisited land cell starts a DFS that sinks the whole island.
 * Time: O(m*n)   Space: O(m*n)
 */

class Solution {
    public int numIslands(char[][] grid) {
        int cnt = 0;
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                if (grid[i][j] == '1') { cnt++; dfs(grid, i, j); }
        return cnt;
    }
    private void dfs(char[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] != '1') return;
        g[i][j] = '0';
        dfs(g, i + 1, j); dfs(g, i - 1, j); dfs(g, i, j + 1); dfs(g, i, j - 1);
    }
}
