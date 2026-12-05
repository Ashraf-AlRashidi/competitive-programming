/*
 * Codeforces 723A - The New Year: Meeting Friends  (Rating 800)
 * https://codeforces.com/contest/723/problem/A
 *
 * Idea: Meeting at the median costs max - min.
 * Time: O(1)   Space: O(1)
 * Tags: implementation, math, sortings
 */

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] x = {sc.nextInt(), sc.nextInt(), sc.nextInt()};
        Arrays.sort(x);
        System.out.println(x[2] - x[0]);
    }
}
