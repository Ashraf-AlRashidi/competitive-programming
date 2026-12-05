/*
 * LeetCode 412. Fizz Buzz  (Easy)
 * https://leetcode.com/problems/fizz-buzz/
 *
 * Idea: Check divisibility by 15, then 3, then 5, else print the number.
 * Time: O(n)   Space: O(1)
 */

import java.util.*;

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> res = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) res.add("FizzBuzz");
            else if (i % 3 == 0) res.add("Fizz");
            else if (i % 5 == 0) res.add("Buzz");
            else res.add(String.valueOf(i));
        }
        return res;
    }
}
