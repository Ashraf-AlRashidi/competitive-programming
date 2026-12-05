/*
 * LeetCode 12. Integer to Roman  (Medium)
 * https://leetcode.com/problems/integer-to-roman/
 *
 * Idea: Greedily subtract the largest value that fits, from 1000 down to 1 including the subtractive pairs.
 * Time: O(1)   Space: O(1)
 */

class Solution {
    public String intToRoman(int num) {
        int[] vals = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] syms = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vals.length; i++) {
            while (num >= vals[i]) { sb.append(syms[i]); num -= vals[i]; }
        }
        return sb.toString();
    }
}
