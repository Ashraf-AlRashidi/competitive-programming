/*
 * Codeforces 279B - Books  (Rating 1400)
 * https://codeforces.com/contest/279/problem/B
 *
 * Idea: Sliding window over the reading times keeping the sum within t, tracking the widest window.
 * Time: O(n)   Space: O(n)
 * Tags: binary search, brute force, implementation, two pointers
 */

import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedInputStream(System.in));
        st.nextToken(); int n = (int) st.nval;
        st.nextToken(); long t = (long) st.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) { st.nextToken(); a[i] = (int) st.nval; }
        int best = 0, l = 0; long sum = 0;
        for (int r = 0; r < n; r++) {
            sum += a[r];
            while (sum > t) sum -= a[l++];
            best = Math.max(best, r - l + 1);
        }
        System.out.println(best);
    }
}
