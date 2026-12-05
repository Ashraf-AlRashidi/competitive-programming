/*
 * HackerRank - Dynamic Array  (Easy, Arrays)
 * https://www.hackerrank.com/challenges/dynamic-array/problem
 *
 * Idea: Keep a list of lists and index them with (x XOR lastAnswer) % n.
 * Time: O(q)   Space: O(q)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), q = sc.nextInt();
        List<List<Integer>> seqs = new ArrayList<>();
        for (int i = 0; i < n; i++) seqs.add(new ArrayList<>());
        int lastAnswer = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int type = sc.nextInt(), x = sc.nextInt(), y = sc.nextInt();
            int idx = (x ^ lastAnswer) % n;
            if (type == 1) {
                seqs.get(idx).add(y);
            } else {
                List<Integer> seq = seqs.get(idx);
                lastAnswer = seq.get(y % seq.size());
                sb.append(lastAnswer).append('\n');
            }
        }
        System.out.print(sb.toString());
    }
}
