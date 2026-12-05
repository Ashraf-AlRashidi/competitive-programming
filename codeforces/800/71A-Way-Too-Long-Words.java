/*
 * Codeforces 71A - Way Too Long Words  (Rating 800)
 * https://codeforces.com/contest/71/problem/A
 *
 * Idea: Short words stay as they are; longer ones become first letter, count, last letter.
 * Time: O(n)   Space: O(n)
 * Tags: strings
 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine().trim();
            if (s.length() > 10) sb.append(s.charAt(0)).append(s.length() - 2).append(s.charAt(s.length() - 1)).append('\n');
            else sb.append(s).append('\n');
        }
        System.out.print(sb);
    }
}
