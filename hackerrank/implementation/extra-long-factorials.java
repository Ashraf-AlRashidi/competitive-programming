/*
 * HackerRank - Extra Long Factorials  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/extra-long-factorials/problem
 *
 * Idea: Multiply 1..n with BigInteger, which handles the huge result.
 * Time: O(n^2) digits   Space: O(n) digits
 */

import java.util.*;
import java.math.BigInteger;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BigInteger f = BigInteger.ONE;
        for (int i = 2; i <= n; i++) f = f.multiply(BigInteger.valueOf(i));
        System.out.println(f);
    }
}
