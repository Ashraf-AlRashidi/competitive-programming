/*
 * HackerRank - Bill Division  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/bon-appetit/problem
 *
 * Idea: Compare the amount charged with half of the bill excluding the item Anna did not eat.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] c = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) { c[i] = sc.nextInt(); total += c[i]; }
        int charged = sc.nextInt();
        int actual = (total - c[k]) / 2;
        if (charged == actual) System.out.println("Bon Appetit");
        else System.out.println(charged - actual);
    }
}
