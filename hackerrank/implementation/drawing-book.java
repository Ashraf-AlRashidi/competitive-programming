/*
 * HackerRank - Drawing Book   (Easy, Implementation)
 * https://www.hackerrank.com/challenges/drawing-book/problem
 *
 * Idea: The answer is the smaller of the page turns from the front and from the back.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), p = sc.nextInt();
        int front = p / 2;
        int back = n / 2 - p / 2;
        System.out.println(Math.min(front, back));
    }
}
