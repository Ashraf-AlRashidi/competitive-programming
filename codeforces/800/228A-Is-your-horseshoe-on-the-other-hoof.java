/*
 * Codeforces 228A - Is your horseshoe on the other hoof?  (Rating 800)
 * https://codeforces.com/contest/228/problem/A
 *
 * Idea: Insert the four colours into a set; the answer is 4 minus the number of distinct colours.
 * Time: O(1)   Space: O(1)
 * Tags: implementation
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < 4; i++) set.add(sc.nextInt());
        System.out.println(4 - set.size());
    }
}
