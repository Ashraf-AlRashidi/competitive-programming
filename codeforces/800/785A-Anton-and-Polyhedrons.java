/*
 * Codeforces 785A - Anton and Polyhedrons  (Rating 800)
 * https://codeforces.com/contest/785/problem/A
 *
 * Idea: Add the face count that belongs to the first letter of each polyhedron name.
 * Time: O(n)   Space: O(1)
 * Tags: implementation, strings
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long total = 0;
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            switch (s.charAt(0)) {
                case 'T': total += 4; break;
                case 'C': total += 6; break;
                case 'O': total += 8; break;
                case 'D': total += 12; break;
                case 'I': total += 20; break;
            }
        }
        System.out.println(total);
    }
}
