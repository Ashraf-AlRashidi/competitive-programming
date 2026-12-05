/*
 * HackerRank - Bigger is Greater  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/bigger-is-greater/problem
 *
 * Idea: Next permutation of the characters: rightmost ascent, swap with the next larger, reverse the suffix.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            char[] w = sc.next().toCharArray();
            int i = w.length - 2;
            while (i >= 0 && w[i] >= w[i + 1]) i--;
            if (i < 0) { System.out.println("no answer"); continue; }
            int j = w.length - 1;
            while (w[j] <= w[i]) j--;
            char tmp = w[i]; w[i] = w[j]; w[j] = tmp;
            for (int a = i + 1, b = w.length - 1; a < b; a++, b--) { tmp = w[a]; w[a] = w[b]; w[b] = tmp; }
            System.out.println(new String(w));
        }
    }
}
