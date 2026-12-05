/*
 * Codeforces 110A - Nearly Lucky Number  (Rating 800)
 * https://codeforces.com/contest/110/problem/A
 *
 * Idea: Count the 4 and 7 digits and check the total is 4 or 7.
 * Time: O(digits)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '4' || c == '7') count++;
        }
        System.out.println((count == 4 || count == 7) ? "YES" : "NO");
    }
}
