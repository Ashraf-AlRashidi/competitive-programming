/*
 * LeetCode 67. Add Binary  (Medium)
 * https://leetcode.com/problems/add-binary/
 *
 * Idea: Add the two strings from the right end with a carry, appending bits and reversing at the end.
 * Time: O(n)   Space: O(n)
 */

class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum % 2);
            carry = sum / 2;
        }
        return sb.reverse().toString();
    }
}
