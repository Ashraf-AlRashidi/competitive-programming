/*
 * HackerRank - Cats and a Mouse  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/cats-and-a-mouse/problem
 *
 * Idea: The nearer cat wins; equal distances leave the mouse.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt(), y = sc.nextInt(), z = sc.nextInt();
            int a = Math.abs(x - z), b = Math.abs(y - z);
            if (a < b) sb.append("Cat A");
            else if (b < a) sb.append("Cat B");
            else sb.append("Mouse C");
            sb.append('\n');
        }
        System.out.print(sb.toString());
    }
}
