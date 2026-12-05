/*
 * Codeforces 490A - Team Olympiad  (Rating 800)
 * https://codeforces.com/contest/490/problem/A
 *
 * Idea: Group the indices by skill, then form min(count) teams.
 * Time: O(n)   Space: O(n)
 * Tags: greedy, implementation, sortings
 */

import java.util.*;
public class P490A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>(), c = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            int t = sc.nextInt();
            if (t == 1) a.add(i); else if (t == 2) b.add(i); else c.add(i);
        }
        int w = Math.min(a.size(), Math.min(b.size(), c.size()));
        System.out.println(w);
        for (int i = 0; i < w; i++) System.out.println(a.get(i) + " " + b.get(i) + " " + c.get(i));
    }
}
