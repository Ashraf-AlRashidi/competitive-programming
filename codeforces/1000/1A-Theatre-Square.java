/*
 * Codeforces 1A - Theatre Square  (Rating 1000)
 * https://codeforces.com/contest/1/problem/A
 *
 * Idea: Ceil-divide both sides of the square by the tile side and multiply the two counts.
 * Time: O(1)   Space: O(1)
 * Tags: math
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), m = sc.nextLong(), a = sc.nextLong();
        System.out.println(((n + a - 1) / a) * ((m + a - 1) / a));
    }
}
