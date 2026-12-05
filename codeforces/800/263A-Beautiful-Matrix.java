/*
 * Codeforces 263A - Beautiful Matrix  (Rating 800)
 * https://codeforces.com/contest/263/problem/A
 *
 * Idea: Read the matrix and print the Manhattan distance of the 1 from the centre cell (3, 3).
 * Time: O(1)   Space: O(1)
 * Tags: implementation
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int r = 1; r <= 5; r++)
            for (int c = 1; c <= 5; c++)
                if (sc.nextInt() == 1) {
                    System.out.println(Math.abs(r - 3) + Math.abs(c - 3));
                    return;
                }
    }
}
