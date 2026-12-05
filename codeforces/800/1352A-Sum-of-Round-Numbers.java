/*
 * Codeforces 1352A - Sum of Round Numbers  (Rating 800)
 * https://codeforces.com/contest/1352/problem/A
 *
 * Idea: Split the number into its non-zero place-value parts.
 * Time: O(digits)   Space: O(digits)
 * Tags: implementation, math
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            List<Integer> parts = new ArrayList<>();
            int place = 1;
            int x = n;
            while (x > 0) {
                int d = x % 10;
                if (d != 0) parts.add(d * place);
                x /= 10;
                place *= 10;
            }
            out.append(parts.size()).append('\n');
            StringBuilder line = new StringBuilder();
            for (int j = parts.size() - 1; j >= 0; j--) {
                if (line.length() > 0) line.append(' ');
                line.append(parts.get(j));
            }
            out.append(line).append('\n');
        }
        System.out.print(out.toString());
    }
}
