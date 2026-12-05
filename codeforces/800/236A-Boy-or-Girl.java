/*
 * Codeforces 236A - Boy or Girl  (Rating 800)
 * https://codeforces.com/contest/236/problem/A
 *
 * Idea: Count distinct letters; odd means a girl, even means a boy.
 * Time: O(n)   Space: O(1)
 * Tags: brute force, implementation, strings
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) set.add(c);
        System.out.println(set.size() % 2 == 1 ? "IGNORE HIM!" : "CHAT WITH HER!");
    }
}
