/*
 * Codeforces 469A - I Wanna Be the Guy  (Rating 800)
 * https://codeforces.com/contest/469/problem/A
 *
 * Idea: Union both players' levels and check that it covers 1..n.
 * Time: O(n)   Space: O(n)
 * Tags: greedy, implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> levels = new HashSet<>();
        int p = sc.nextInt();
        for (int i = 0; i < p; i++) levels.add(sc.nextInt());
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) levels.add(sc.nextInt());
        System.out.println(levels.size() == n ? "I become the guy." : "Oh, my keyboard!");
    }
}
