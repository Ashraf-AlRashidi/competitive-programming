/*
 * LeetCode 118. Pascal's Triangle  (Easy)
 * https://leetcode.com/problems/pascals-triangle/
 *
 * Idea: Edges are 1 and every inner cell is the sum of the two above it.
 * Time: O(n^2)   Space: O(n^2)
 */

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) row.add(1);
                else row.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
            }
            res.add(row);
        }
        return res;
    }
}
