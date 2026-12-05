/*
 * Codeforces 443A - Anton and Letters  (Rating 800)
 * https://codeforces.com/contest/443/problem/A
 *
 * Idea: Collect the letters inside the braces into a set and print its size.
 * Time: O(n)   Space: O(1)
 * Tags: constructive algorithms, implementation
 */

import java.util.Scanner;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        HashSet<Character> set = new HashSet<>();
        for (char c : line.toCharArray()) {
            if (c >= 'a' && c <= 'z') set.add(c);
        }
        System.out.println(set.size());
    }
}
