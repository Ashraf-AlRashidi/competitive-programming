/*
 * HackerRank - Counting Valleys  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/counting-valleys/problem
 *
 * Idea: Track the altitude; every step up that returns to sea level closes one valley.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int level = 0, valleys = 0;
        for (char c : s.toCharArray()) {
            if (c == 'U') {
                level++;
                if (level == 0) valleys++;
            } else {
                level--;
            }
        }
        System.out.println(valleys);
    }
}
