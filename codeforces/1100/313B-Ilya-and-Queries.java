/*
 * Codeforces 313B - Ilya and Queries  (Rating 1100)
 * https://codeforces.com/contest/313/problem/B
 *
 * Idea: Prefix sums of the positions where s[i] == s[i-1]; each query is one range sum.
 * Time: O(n + m)   Space: O(n)
 * Tags: dp, implementation
 */

import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int n = s.length();
        int[] p = new int[n + 1];
        for (int i = 1; i < n; i++) p[i + 1] = p[i] + (s.charAt(i) == s.charAt(i - 1) ? 1 : 0);
        int m = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (m-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken()), r = Integer.parseInt(st.nextToken());
            sb.append(p[r] - p[l]).append("\n");
        }
        System.out.print(sb);
    }
}
