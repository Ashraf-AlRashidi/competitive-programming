/*
 * HackerRank - Sparse Arrays  (Medium, Arrays)
 * https://www.hackerrank.com/challenges/sparse-arrays/problem
 *
 * Idea: Scan the list for each query string and count the matches.
 * Time: O(n*q)   Space: O(n)
 */

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < n; i++) strings.add(sc.nextLine());
        int q = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < q; i++) {
            String query = sc.nextLine();
            int count = 0;
            for (String s : strings) if (s.equals(query)) count++;
            System.out.println(count);
        }
    }
}
