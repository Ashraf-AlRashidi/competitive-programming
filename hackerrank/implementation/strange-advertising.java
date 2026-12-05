/*
 * HackerRank - Viral Advertising  (Easy, Implementation)
 * https://www.hackerrank.com/challenges/strange-advertising/problem
 *
 * Idea: Each day half the viewers like it and each liker shares it with three friends.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int shared = 5, cumulative = 0;
        for (int day = 0; day < n; day++) {
            int liked = shared / 2;
            cumulative += liked;
            shared = liked * 3;
        }
        System.out.println(cumulative);
    }
}
