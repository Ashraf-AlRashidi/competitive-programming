/*
 * Codeforces 459B - Pashmak and Flowers  (Rating 1300)
 * https://codeforces.com/contest/459/problem/B
 *
 * Idea: Track the minimum and maximum values and how often each occurs; the pair count is their product.
 * Time: O(n)   Space: O(1)
 * Tags: combinatorics, implementation, sortings
 */

import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedInputStream(System.in));
        st.nextToken(); int n = (int) st.nval;
        long mx = Long.MIN_VALUE, mn = Long.MAX_VALUE, cm = 0, cn = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken(); long x = (long) st.nval;
            if (x > mx) { mx = x; cm = 1; } else if (x == mx) cm++;
            if (x < mn) { mn = x; cn = 1; } else if (x == mn) cn++;
        }
        System.out.println((mx - mn) + " " + (mx == mn ? (long) n * (n - 1) / 2 : cm * cn));
    }
}
