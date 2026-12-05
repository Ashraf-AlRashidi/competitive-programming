/*
 * HackerRank - The Time in Words  (Medium, Implementation)
 * https://www.hackerrank.com/challenges/the-time-in-words/problem
 *
 * Idea: Handle the special minutes (0, 15, 30, 45) and otherwise read the minute count as words past or to the hour.
 * Time: O(1)   Space: O(1)
 */

import java.util.*;
public class Solution {
    static String[] W = {"zero","one","two","three","four","five","six","seven","eight","nine","ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen","twenty","twenty one","twenty two","twenty three","twenty four","twenty five","twenty six","twenty seven","twenty eight","twenty nine"};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt(), m = sc.nextInt();
        String res;
        if (m == 0) res = W[h] + " o' clock";
        else if (m == 15) res = "quarter past " + W[h];
        else if (m == 30) res = "half past " + W[h];
        else if (m == 45) res = "quarter to " + W[h % 12 + 1];
        else if (m < 30) res = W[m] + (m == 1 ? " minute" : " minutes") + " past " + W[h];
        else res = W[60 - m] + ((60 - m) == 1 ? " minute" : " minutes") + " to " + W[h % 12 + 1];
        System.out.println(res);
    }
}
