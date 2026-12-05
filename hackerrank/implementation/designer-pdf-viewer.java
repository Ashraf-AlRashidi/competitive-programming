/*
 * HackerRank - Designer PDF Viewer  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/designer-pdf-viewer/problem
 *
 * Idea: The area is the tallest letter of the word times the word length.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] h = new int[26];
        for (int i = 0; i < 26; i++) h[i] = sc.nextInt();
        String word = sc.next();
        int max = 0;
        for (char c : word.toCharArray()) max = Math.max(max, h[c - 'a']);
        System.out.println(max * word.length());
    }
}
