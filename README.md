# Competitive Programming Solutions

Accepted solutions to **282 problems** in Java — Codeforces, LeetCode and HackerRank.

**Ashraf Alrashidi** · Ashraf Elrashidy · اشرف الرشيدي

Every file carries a short note on the idea and the complexity at the top, and this page links to all of them.

## Overview

| Platform | Problems | Profile |
|---|---|---|
| Codeforces | 89 | [Ashraf_Alrashidi](https://codeforces.com/profile/Ashraf_Alrashidi) |
| LeetCode | 116 | [Ashraf_Alrashidi](https://leetcode.com/u/Ashraf_Alrashidi/) |
| HackerRank | 77 | [elfrouna](https://www.hackerrank.com/profile/elfrouna) |
| **Total** | **282** | |

## Repository layout

```
codeforces/<rating>/<contest><index>-<name>.java
leetcode/<easy|medium|hard>/<number>-<slug>.java
hackerrank/<track>/<slug>.java
```

## Codeforces — 89 problems

Ratings: 800 (61), 900 (6), 1000 (4), 1100 (3), 1200 (6), 1300 (7), 1400 (1), 1500 (1)

| # | Problem | Rating | Idea | Time | Space |
|---|---|---|---|---|---|
| 1 | [118A String Task](https://codeforces.com/contest/118/problem/A) | 1000 | Lowercase the string, drop vowels, and prefix every remaining consonant with a dot. | O(n) | O(n) |
| 2 | [1A Theatre Square](https://codeforces.com/contest/1/problem/A) | 1000 | Ceil-divide both sides of the square by the tile side and multiply the two counts. | O(1) | O(1) |
| 3 | [379A New Year Candles](https://codeforces.com/contest/379/problem/A) | 1000 | Simulate: every b burnt candles give one new one; keep the leftover remainder and repeat. | O(log_b a) | O(1) |
| 4 | [69A Young Physicist](https://codeforces.com/contest/69/problem/A) | 1000 | Sum each of the three coordinate columns and check that all three totals are zero. | O(n) | O(1) |
| 5 | [313B Ilya and Queries](https://codeforces.com/contest/313/problem/B) | 1100 | Prefix sums of the positions where s[i] == s[i-1]; each query is one range sum. | O(n + m) | O(n) |
| 6 | [363B Fence](https://codeforces.com/contest/363/problem/B) | 1100 | Prefix sums plus a sliding window of width k to find the window with the smallest sum. | O(n) | O(n) |
| 7 | [456A Laptops](https://codeforces.com/contest/456/problem/A) | 1100 | Sort the laptops by price and check that the qualities are not increasing. | O(n log n) | O(n) |
| 8 | [1352C K-th Not Divisible by n](https://codeforces.com/contest/1352/problem/C) | 1200 | Skip the multiples of n with k + (k - 1) / (n - 1); no simulation needed. | O(1) | O(1) |
| 9 | [466A Cheap Travel](https://codeforces.com/contest/466/problem/A) | 1200 | Take the cheapest mix of single rides, m-ride tickets and one extra m-ticket for the remainder. | O(1) | O(1) |
| 10 | [474B Worms](https://codeforces.com/contest/474/problem/B) | 1200 | Prefix sums of the pile sizes, then a binary search per query to find the pile holding that worm. | O(n + m log n) | O(n) |
| 11 | [489B BerSU Ball](https://codeforces.com/contest/489/problem/B) | 1200 | Sort both arrays and match with two pointers, pairing whenever the skill gap is at most 1. | O(n log n) | O(1) |
| 12 | [492B Vanya and Lanterns](https://codeforces.com/contest/492/problem/B) | 1200 | Sort the lanterns and take half of the largest gap; the two edges only need the distance to the end. | O(n log n) | O(n) |
| 13 | [514A Chewbaсca and Number](https://codeforces.com/contest/514/problem/A) | 1200 | Replace each digit d by min(d, 9 - d), keeping the leading digit non-zero. | O(digits) | O(digits) |
| 14 | [1294C Product of Three Numbers](https://codeforces.com/contest/1294/problem/C) | 1300 | Greedily pull two different small factors out of n, then check the leftover is a third distinct factor > 1. | O(sqrt n) | O(1) |
| 15 | [189A Cut Ribbon](https://codeforces.com/contest/189/problem/A) | 1300 | DP over ribbon length: dp[i] = best pieces using cuts a, b, c. | O(n) | O(n) |
| 16 | [230B T-primes](https://codeforces.com/contest/230/problem/B) | 1300 | Sieve primes up to 10^6, then a number is a T-prime iff it is a perfect square with a prime root. | O(N log log N + n) | O(N) |
| 17 | [25A IQ test](https://codeforces.com/contest/25/problem/A) | 1300 | Count evens and odds; the single one of its kind is the answer. | O(n) | O(1) |
| 18 | [451B Sort the Array](https://codeforces.com/contest/451/problem/B) | 1300 | Compare with the sorted array, reverse the mismatched segment and check it now matches. | O(n log n) | O(n) |
| 19 | [459B Pashmak and Flowers](https://codeforces.com/contest/459/problem/B) | 1300 | Track the minimum and maximum values and how often each occurs; the pair count is their product. | O(n) | O(1) |
| 20 | [4C Registration System](https://codeforces.com/contest/4/problem/C) | 1300 | Hash map from name to how many times it was taken; a repeat gets the name with its count appended. | O(n) | O(n) |
| 21 | [279B Books](https://codeforces.com/contest/279/problem/B) | 1400 | Sliding window over the reading times keeping the sum within t, tracking the widest window. | O(n) | O(n) |
| 22 | [455A Boredom](https://codeforces.com/contest/455/problem/A) | 1500 | Bucket the values, then DP: dp[i] = max(dp[i-1], dp[i-2] + count[i] * i). | O(n + maxA) | O(maxA) |
| 23 | [110A Nearly Lucky Number](https://codeforces.com/contest/110/problem/A) | 800 | Count the 4 and 7 digits and check the total is 4 or 7. | O(digits) | O(1) |
| 24 | [112A Petya and Strings](https://codeforces.com/contest/112/problem/A) | 800 | Lowercase both strings and compare them lexicographically. | O(n) | O(1) |
| 25 | [116A Tram](https://codeforces.com/contest/116/problem/A) | 800 | Keep a running passenger count and record its maximum. | O(n) | O(1) |
| 26 | [1328A Divisibility Problem](https://codeforces.com/contest/1328/problem/A) | 800 | (b - a % b) % b moves give the next multiple of b. | O(1) | O(1) |
| 27 | [1352A Sum of Round Numbers](https://codeforces.com/contest/1352/problem/A) | 800 | Split the number into its non-zero place-value parts. | O(digits) | O(digits) |
| 28 | [1367A Short Substrings](https://codeforces.com/contest/1367/problem/A) | 800 | Take every second character of b and append the final one. | O(n) | O(n) |
| 29 | [136A Presents](https://codeforces.com/contest/136/problem/A) | 800 | Invert the permutation: res[given] = position. | O(n) | O(n) |
| 30 | [141A Amusing Joke](https://codeforces.com/contest/141/problem/A) | 800 | Letter counts of a + b, then subtract the letters of c; every count must end at zero. | O(n) | O(1) |
| 31 | [144A Arrival of the General](https://codeforces.com/contest/144/problem/A) | 800 | Moves equal the index of the maximum plus n-1 minus the index of the minimum, minus one when the maximum sits to the left. | O(n) | O(1) |
| 32 | [148A Insomnia cure](https://codeforces.com/contest/148/problem/A) | 800 | Count the numbers up to d divisible by at least one of k, l, m, n. | O(d) | O(1) |
| 33 | [155A I_love_\%username\%](https://codeforces.com/contest/155/problem/A) | 800 | Count the scores that beat the running best or worst. | O(n) | O(1) |
| 34 | [1560A Dislike of Threes](https://codeforces.com/contest/1560/problem/A) | 800 | Walk the naturals, skipping multiples of 3 and numbers ending in 3, until the k-th one. | O(k) | O(1) |
| 35 | [158A Next Round](https://codeforces.com/contest/158/problem/A) | 800 | Count the scores that are at least the k-th score and positive. | O(n) | O(n) |
| 36 | [1624A Plus One on the Subset](https://codeforces.com/contest/1624/problem/A) | 800 | Every element can reach the maximum, so the answer is max - min. | O(n) | O(1) |
| 37 | [1703A YES or YES?](https://codeforces.com/contest/1703/problem/A) | 800 | Case-insensitive comparison with yes. | O(1) | O(1) |
| 38 | [1742A Sum](https://codeforces.com/contest/1742/problem/A) | 800 | Check whether any two of the three numbers add up to the third. | O(1) | O(1) |
| 39 | [1760A Medium Number](https://codeforces.com/contest/1760/problem/A) | 800 | The middle value is the sum minus the maximum and the minimum. | O(1) | O(1) |
| 40 | [1791A Codeforces Checking](https://codeforces.com/contest/1791/problem/A) | 800 | Check whether the character appears in the word codeforces. | O(1) | O(1) |
| 41 | [1873A Short Sort](https://codeforces.com/contest/1873/problem/A) | 800 | With three letters, one swap can fix exactly two misplaced positions, so at most two may differ from abc. | O(1) | O(1) |
| 42 | [1915A Odd One Out](https://codeforces.com/contest/1915/problem/A) | 800 | XOR the three numbers; the equal pair cancels out and leaves the odd one. | O(1) | O(1) |
| 43 | [200B Drinks](https://codeforces.com/contest/200/problem/B) | 800 | The orange volume is the average of the given percentages. | O(n) | O(1) |
| 44 | [228A Is your horseshoe on the other hoof?](https://codeforces.com/contest/228/problem/A) | 800 | Insert the four colours into a set; the answer is 4 minus the number of distinct colours. | O(1) | O(1) |
| 45 | [231A Team](https://codeforces.com/contest/231/problem/A) | 800 | Count the rows where at least two of the three friends agree. | O(n) | O(1) |
| 46 | [236A Boy or Girl](https://codeforces.com/contest/236/problem/A) | 800 | Count distinct letters; odd means a girl, even means a boy. | O(n) | O(1) |
| 47 | [263A Beautiful Matrix](https://codeforces.com/contest/263/problem/A) | 800 | Read the matrix and print the Manhattan distance of the 1 from the centre cell (3, 3). | O(1) | O(1) |
| 48 | [266A Stones on the Table](https://codeforces.com/contest/266/problem/A) | 800 | Count the neighbouring pairs of equal colours; each one needs a removal. | O(n) | O(1) |
| 49 | [268A Games](https://codeforces.com/contest/268/problem/A) | 800 | For every pair of teams check whether one's home colour equals the other's away colour. | O(n^2) | O(n) |
| 50 | [271A Beautiful Year](https://codeforces.com/contest/271/problem/A) | 800 | Increment the year and test each candidate until all four digits are distinct. | O(k) | O(1) |
| 51 | [281A Word Capitalization](https://codeforces.com/contest/281/problem/A) | 800 | Uppercase the first character and keep the rest. | O(n) | O(n) |
| 52 | [282A Bit++](https://codeforces.com/contest/282/problem/A) | 800 | Each statement is either an increment or a decrement; count both. | O(n) | O(1) |
| 53 | [339A Helpful Maths](https://codeforces.com/contest/339/problem/A) | 800 | Split the sum on '+', sort the numbers and join them back with '+'. | O(n log n) | O(n) |
| 54 | [344A Magnets](https://codeforces.com/contest/344/problem/A) | 800 | Count how many times the magnet orientation changes, plus one. | O(n) | O(1) |
| 55 | [41A Translation](https://codeforces.com/contest/41/problem/A) | 800 | Reverse s and compare it with t. | O(n) | O(n) |
| 56 | [427A Police Recruits](https://codeforces.com/contest/427/problem/A) | 800 | Track available officers; a crime with none available is left untreated. | O(n) | O(1) |
| 57 | [432A Choosing Teams](https://codeforces.com/contest/432/problem/A) | 800 | Count participants who can still take k contests, then divide by three. | O(n) | O(1) |
| 58 | [443A Anton and Letters](https://codeforces.com/contest/443/problem/A) | 800 | Collect the letters inside the braces into a set and print its size. | O(n) | O(1) |
| 59 | [467A George and Accommodation](https://codeforces.com/contest/467/problem/A) | 800 | Count the rooms with at least two free places. | O(n) | O(1) |
| 60 | [469A I Wanna Be the Guy](https://codeforces.com/contest/469/problem/A) | 800 | Union both players' levels and check that it covers 1..n. | O(n) | O(n) |
| 61 | [472A Design Tutorial: Learn from Math](https://codeforces.com/contest/472/problem/A) | 800 | Even n splits into 4 and n-4, odd n into 9 and n-9; both parts are composite. | O(1) | O(1) |
| 62 | [490A Team Olympiad](https://codeforces.com/contest/490/problem/A) | 800 | Group the indices by skill, then form min(count) teams. | O(n) | O(n) |
| 63 | [4A Watermelon](https://codeforces.com/contest/4/problem/A) | 800 | The weight must be even and greater than two. | O(1) | O(1) |
| 64 | [509A Maximum in Table](https://codeforces.com/contest/509/problem/A) | 800 | Fill the table where each cell is the sum of the one above and the one to the left. | O(n^2) | O(n^2) |
| 65 | [50A Domino piling](https://codeforces.com/contest/50/problem/A) | 800 | Two cells per domino, so the answer is m * n / 2. | O(1) | O(1) |
| 66 | [510A Fox And Snake](https://codeforces.com/contest/510/problem/A) | 800 | Print full rows on odd lines and alternate right/left columns for the rows in between. | O(n*m) | O(1) |
| 67 | [520A Pangram](https://codeforces.com/contest/520/problem/A) | 800 | Lowercase the string and check that all 26 letters appear. | O(n) | O(1) |
| 68 | [546A Soldier and Bananas](https://codeforces.com/contest/546/problem/A) | 800 | The total cost is k * w * (w + 1) / 2; borrow whatever exceeds n. | O(1) | O(1) |
| 69 | [581A Vasya the Hipster](https://codeforces.com/contest/581/problem/A) | 800 | Wear different colours as often as the smaller pile allows, then pair the rest. | O(1) | O(1) |
| 70 | [59A Word](https://codeforces.com/contest/59/problem/A) | 800 | Count upper and lower case letters and convert the whole word to the winning case. | O(n) | O(n) |
| 71 | [617A Elephant](https://codeforces.com/contest/617/problem/A) | 800 | Five steps at a time, so ceil(x / 5). | O(1) | O(1) |
| 72 | [61A Ultra-Fast Mathematician](https://codeforces.com/contest/61/problem/A) | 800 | Bitwise XOR of the two binary strings, character by character. | O(n) | O(n) |
| 73 | [630A Again Twenty Five!](https://codeforces.com/contest/630/problem/A) | 800 | Any power of 5 above the first ends in 25. | O(1) | O(1) |
| 74 | [677A Vanya and Fence](https://codeforces.com/contest/677/problem/A) | 800 | Each person wider than the fence takes two units, everyone else one. | O(n) | O(1) |
| 75 | [703A Mishka and Game](https://codeforces.com/contest/703/problem/A) | 800 | Count the rounds won by each player and compare. | O(n) | O(1) |
| 76 | [705A Hulk](https://codeforces.com/contest/705/problem/A) | 800 | Build the sentence by alternating hate and love, joining the parts with that. | O(n) | O(n) |
| 77 | [71A Way Too Long Words](https://codeforces.com/contest/71/problem/A) | 800 | Short words stay as they are; longer ones become first letter, count, last letter. | O(n) | O(n) |
| 78 | [723A The New Year: Meeting Friends](https://codeforces.com/contest/723/problem/A) | 800 | Meeting at the median costs max - min. | O(1) | O(1) |
| 79 | [732A Buy a Shovel](https://codeforces.com/contest/732/problem/A) | 800 | Try shovels one by one until the price ends in 0 or in r. | O(10) | O(1) |
| 80 | [734A Anton and Danik](https://codeforces.com/contest/734/problem/A) | 800 | Count the games Anton won and compare with Danik's. | O(n) | O(1) |
| 81 | [750A New Year and Hurry](https://codeforces.com/contest/750/problem/A) | 800 | Add problems while the cumulative 5*i stays within 240 - k minutes. | O(n) | O(1) |
| 82 | [785A Anton and Polyhedrons](https://codeforces.com/contest/785/problem/A) | 800 | Add the face count that belongs to the first letter of each polyhedron name. | O(n) | O(1) |
| 83 | [977A Wrong Subtraction](https://codeforces.com/contest/977/problem/A) | 800 | Repeat k times: divide by 10 when the number ends in 0, otherwise subtract one. | O(k) | O(1) |
| 84 | [133A HQ9+](https://codeforces.com/contest/133/problem/A) | 900 | The program prints if the string contains H, Q or 9. | O(n) | O(1) |
| 85 | [160A Twins](https://codeforces.com/contest/160/problem/A) | 900 | Sort the coins descending and take them until the sum is more than half the total. | O(n log n) | O(n) |
| 86 | [318A Even Odds](https://codeforces.com/contest/318/problem/A) | 900 | There are (n+1)/2 odd numbers; k in that range maps to 2k-1, otherwise to 2(k-odds). | O(1) | O(1) |
| 87 | [337A Puzzles](https://codeforces.com/contest/337/problem/A) | 900 | Sort the puzzle sizes and take the smallest difference over any window of n. | O(m log m) | O(m) |
| 88 | [580A Kefa and First Steps](https://codeforces.com/contest/580/problem/A) | 900 | Length of the longest non-decreasing run. | O(n) | O(1) |
| 89 | [96A Football](https://codeforces.com/contest/96/problem/A) | 900 | Dangerous when seven players of the same team stand in a row. | O(n) | O(1) |

## LeetCode — 116 problems

Difficulty: Easy (43), Medium (62), Hard (11)

| # | Problem | Difficulty | Idea | Time | Space |
|---|---|---|---|---|---|
| 1 | [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Remember each value's index in a hash map and look for target - nums[i] before inserting. | O(n) | O(n) |
| 2 | [9. Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | Reject negatives, then compare the digits from both ends of the string form. | O(d) | O(d) |
| 3 | [13. Roman to Integer](https://leetcode.com/problems/roman-to-integer/) | Easy | Add each numeral, subtracting it instead when the next numeral is larger. | O(n) | O(1) |
| 4 | [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | Start from the first word and shrink the candidate prefix until every word starts with it. | O(S) | O(1) |
| 5 | [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Push openers on a stack and require the matching opener for every closer; the stack must end empty. | O(n) | O(n) |
| 6 | [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Splice the smaller head onto a dummy tail until one list runs out, then attach the rest. | O(n + m) | O(1) |
| 7 | [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Keep a write index for the last unique value and copy forward whenever a new value appears. | O(n) | O(1) |
| 8 | [27. Remove Element](https://leetcode.com/problems/remove-element/) | Easy | Compact the values that differ from val to the front and return the new length. | O(n) | O(1) |
| 9 | [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) | Easy | Binary search; the lower bound left over is the insert position. | O(log n) | O(1) |
| 10 | [58. Length of Last Word](https://leetcode.com/problems/length-of-last-word/) | Easy | Trim the string, split on whitespace and take the length of the final word. | O(n) | O(n) |
| 11 | [66. Plus One](https://leetcode.com/problems/plus-one/) | Easy | Increment from the right; nines become zeros and carry, and an all-nine number grows by one digit. | O(n) | O(1) |
| 12 | [69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) | Easy | Binary search the answer in [1, x/2] and return the largest mid whose square fits. | O(log x) | O(1) |
| 13 | [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | The number of ways follows Fibonacci; keep the last two values only. | O(n) | O(1) |
| 14 | [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | Fill nums1 from the back so no element is overwritten before it is used. | O(m + n) | O(1) |
| 15 | [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Easy | Iterative inorder: push the left spine, pop a node, visit it, then move to its right child. | O(n) | O(n) |
| 16 | [100. Same Tree](https://leetcode.com/problems/same-tree/) | Easy | Compare values and recurse into both children; two nulls match. | O(n) | O(h) |
| 17 | [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | Easy | Mirror check: left of one subtree against right of the other. | O(n) | O(h) |
| 18 | [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Depth is one plus the deeper of the two subtrees. | O(n) | O(h) |
| 19 | [118. Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | Edges are 1 and every inner cell is the sum of the two above it. | O(n^2) | O(n^2) |
| 20 | [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Track the lowest price so far and the best profit from selling after it. | O(n) | O(1) |
| 21 | [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two pointers skipping non-alphanumeric characters and comparing case-insensitively. | O(n) | O(1) |
| 22 | [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | XOR all values; pairs cancel and the unique value remains. | O(n) | O(1) |
| 23 | [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Floyd's tortoise and hare: if the pointers ever meet there is a cycle. | O(n) | O(1) |
| 24 | [168. Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) | Easy | Repeatedly take (n-1) mod 26 as a letter and divide by 26, then reverse. | O(log n) | O(log n) |
| 25 | [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Boyer-Moore voting: keep a candidate and a balance that resets at zero. | O(n) | O(1) |
| 26 | [171. Excel Sheet Column Number](https://leetcode.com/problems/excel-sheet-column-number/) | Easy | Accumulate base-26: res = res * 26 + (letter - 'A' + 1). | O(n) | O(1) |
| 27 | [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | Integer.bitCount counts the set bits directly. | O(1) | O(1) |
| 28 | [202. Happy Number](https://leetcode.com/problems/happy-number/) | Easy | Sum the squares of the digits until 1, remembering seen values to detect a cycle. | O(log n) | O(log n) |
| 29 | [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Walk the list once, re-pointing each node to its predecessor. | O(n) | O(1) |
| 30 | [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | A set that refuses an insert means the value already appeared. | O(n) | O(n) |
| 31 | [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Swap the two children and recurse into both. | O(n) | O(h) |
| 32 | [231. Power of Two](https://leetcode.com/problems/power-of-two/) | Easy | A power of two has exactly one set bit, so n & (n - 1) is zero. | O(1) | O(1) |
| 33 | [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Count letters up for s and down for t; every counter must return to zero. | O(n) | O(1) |
| 34 | [258. Add Digits](https://leetcode.com/problems/add-digits/) | Easy | The digital root is 1 + (n - 1) % 9, with 0 handled separately. | O(1) | O(1) |
| 35 | [268. Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Subtract the array sum from n(n+1)/2. | O(n) | O(1) |
| 36 | [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Write the non-zero values forward, then fill the rest with zeros. | O(n) | O(1) |
| 37 | [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Swap characters from both ends moving inward. | O(n) | O(1) |
| 38 | [383. Ransom Note](https://leetcode.com/problems/ransom-note/) | Easy | Count the magazine letters and spend one for each letter of the note. | O(n + m) | O(1) |
| 39 | [412. Fizz Buzz](https://leetcode.com/problems/fizz-buzz/) | Easy | Check divisibility by 15, then 3, then 5, else print the number. | O(n) | O(1) |
| 40 | [792. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Halve the range until the target is found or the range is empty. | O(log n) | O(1) |
| 41 | [1019. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/) | Easy | The largest square sits at one of the two ends, so fill the result from the back with two pointers. | O(n) | O(n) |
| 42 | [1528. Kids With the Greatest Number of Candies](https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/) | Easy | Compare candies[i] + extraCandies with the maximum of the array. | O(n) | O(n) |
| 43 | [1603. Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) | Easy | Add each element to its predecessor in place. | O(n) | O(1) |
| 44 | [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Hard | Binary search the split point on the smaller array so the left halves are both no larger than the right halves. | O(log min(m,n)) | O(1) |
| 45 | [10. Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | Hard | DP over prefixes; a star either matches zero of the previous character or extends a match. | O(m*n) | O(m*n) |
| 46 | [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | Keep the current head of every list in a min-heap and always take the smallest. | O(N log k) | O(k) |
| 47 | [32. Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) | Hard | Stack of indices with a base marker; the widest gap after each pop is the answer. | O(n) | O(n) |
| 48 | [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | Swap each value into position value-1, then the first index that does not hold i+1 is the answer. | O(n) | O(1) |
| 49 | [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two pointers with the highest wall seen on each side; the shorter side decides how much water sits there. | O(n) | O(1) |
| 50 | [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) | Hard | Greedy scan that remembers the last star and the position it matched from, backtracking only to that star. | O(n*m) | O(1) |
| 51 | [51. N-Queens](https://leetcode.com/problems/n-queens/) | Hard | Backtrack row by row, rejecting columns and both diagonals that are already occupied. | O(n!) | O(n) |
| 52 | [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | Monotonic stack of increasing bar indices; each bar is popped when a shorter one arrives and its width is measured. | O(n) | O(n) |
| 53 | [85. Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/) | Hard | Build a histogram height per column for every row and reuse the largest-rectangle-in-histogram routine. | O(rows*cols) | O(cols) |
| 54 | [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Deque of indices with decreasing values; drop indices that leave the window and values smaller than the incoming one. | O(n) | O(k) |
| 55 | [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | Digit-by-digit addition with a carry, building the result list as you go. | O(max(n,m)) | O(max(n,m)) |
| 56 | [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Store the last index of each character and jump the window start past a repeat. | O(n) | O(1) |
| 57 | [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | Expand around every centre, both odd and even, and keep the longest span. | O(n^2) | O(1) |
| 58 | [6. Zigzag Conversion](https://leetcode.com/problems/zigzag-conversion/) | Medium | Append each character to the current row and bounce the row index between the top and bottom. | O(n) | O(n) |
| 59 | [8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) | Medium | Skip spaces, read the sign, accumulate digits and clamp to the int range. | O(n) | O(1) |
| 60 | [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers from the ends; moving the shorter line is the only way to find more area. | O(n) | O(1) |
| 61 | [12. Integer to Roman](https://leetcode.com/problems/integer-to-roman/) | Medium | Greedily subtract the largest value that fits, from 1000 down to 1 including the subtractive pairs. | O(1) | O(1) |
| 62 | [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Sort, fix one index, and solve the rest with two pointers while skipping duplicate values. | O(n^2) | O(1) |
| 63 | [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | Medium | Backtrack over the letters of each digit. | O(4^n) | O(n) |
| 64 | [18. 4Sum](https://leetcode.com/problems/4sum/) | Medium | Two nested fixed indices plus a two-pointer sweep on the sorted array, skipping duplicates at every level. | O(n^3) | O(1) |
| 65 | [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | Advance a fast pointer n+1 steps, then move both until fast ends; slow is just before the node to drop. | O(n) | O(1) |
| 66 | [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | Backtrack, adding an opening while any remain and a closing only when it keeps the string balanced. | O(4^n / sqrt n) | O(n) |
| 67 | [24. Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) | Medium | Dummy head plus three pointers to rewire each pair in place. | O(n) | O(1) |
| 68 | [31. Next Permutation](https://leetcode.com/problems/next-permutation/) | Medium | Find the rightmost ascent, swap it with the smallest larger value to its right, then reverse the suffix. | O(n) | O(1) |
| 69 | [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Binary search that first decides which half is sorted, then checks whether the target lies inside it. | O(log n) | O(1) |
| 70 | [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Medium | Two binary searches, one biased left for the first index and one biased right for the last. | O(log n) | O(1) |
| 71 | [39. Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Backtracking that may reuse the same candidate and moves on only when the remainder is exhausted or negative. | O(2^t) | O(t) |
| 72 | [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Backtrack with a used[] array, appending every complete arrangement. | O(n!) | O(n) |
| 73 | [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Transpose the matrix, then reverse every row. | O(n^2) | O(1) |
| 74 | [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Use the sorted word as the hash key and collect the words sharing it. | O(n*k log k) | O(n*k) |
| 75 | [50. Pow(x, n)](https://leetcode.com/problems/powx-n/) | Medium | Binary exponentiation: square the half result and multiply once more when the exponent is odd. | O(log n) | O(log n) |
| 76 | [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Kadane: extend the current run or restart from the current element, keeping the best. | O(n) | O(1) |
| 77 | [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | Walk the four boundaries inward: top row, right column, bottom row, left column, shrinking each side. | O(m*n) | O(1) |
| 78 | [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Track the furthest index reachable so far; if the scan passes it, the end is unreachable. | O(n) | O(1) |
| 79 | [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Sort by start time and extend the current interval whenever the next one begins before it ends. | O(n log n) | O(n) |
| 80 | [62. Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | Grid DP: every cell is the sum of the paths to the cell above and the cell to the left. | O(m*n) | O(m*n) |
| 81 | [64. Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | Medium | Accumulate the cheapest cost from the top or the left into the grid itself. | O(m*n) | O(1) |
| 82 | [67. Add Binary](https://leetcode.com/problems/add-binary/) | Medium | Add the two strings from the right end with a carry, appending bits and reversing at the end. | O(n) | O(n) |
| 83 | [72. Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | DP where a match keeps the diagonal and a mismatch costs one plus the best of insert, delete and replace. | O(m*n) | O(m*n) |
| 84 | [73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | Medium | Record which rows and columns contain a zero first, then zero them in a second pass. | O(m*n) | O(m+n) |
| 85 | [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | Treat the matrix as one sorted array and binary search with mid / cols and mid % cols. | O(log(m*n)) | O(1) |
| 86 | [75. Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | Dutch national flag: three pointers keep 0s on the left, 2s on the right and 1s in between. | O(n) | O(1) |
| 87 | [78. Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking that either skips or takes each element. | O(n*2^n) | O(n) |
| 88 | [79. Word Search](https://leetcode.com/problems/word-search/) | Medium | DFS from every cell, marking visited letters and restoring them on the way back. | O(m*n*4^L) | O(L) |
| 89 | [91. Decode Ways](https://leetcode.com/problems/decode-ways/) | Medium | DP where a digit contributes dp[i-1] and a valid two-digit group adds dp[i-2]. | O(n) | O(n) |
| 90 | [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Recurse with an open (low, high) range that tightens at every node. | O(n) | O(h) |
| 91 | [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | BFS processing exactly the current queue size for each level. | O(n) | O(n) |
| 92 | [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Put the values in a set and only start counting from numbers whose predecessor is absent. | O(n) | O(n) |
| 93 | [139. Word Break](https://leetcode.com/problems/word-break/) | Medium | dp[i] is true when some j has dp[j] and s[j..i) in the dictionary. | O(n^2) | O(n) |
| 94 | [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | Track the maximum and minimum product ending at each index, since a negative flips them. | O(n) | O(1) |
| 95 | [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Binary search comparing the middle element with the right end to discard the sorted half. | O(log n) | O(1) |
| 96 | [198. House Robber](https://leetcode.com/problems/house-robber/) | Medium | dp[i] = max(dp[i-1], dp[i-2] + nums[i]) with two rolling variables. | O(n) | O(1) |
| 97 | [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Every unvisited land cell starts a DFS that sinks the whole island. | O(m*n) | O(m*n) |
| 98 | [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Kahn's topological sort: repeatedly remove courses with no remaining prerequisites. | O(V + E) | O(V + E) |
| 99 | [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Keep a min-heap of size k; its root is the k-th largest. | O(n log k) | O(k) |
| 100 | [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Iterative inorder traversal, counting nodes until the k-th is reached. | O(h + k) | O(h) |
| 101 | [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix products in the result array, then a suffix product sweep multiplied in. | O(n) | O(1) |
| 102 | [300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Patience sorting: keep the smallest possible tail for each length and binary search it. | O(n log n) | O(n) |
| 103 | [322. Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Unbounded knapsack: dp[amount] = 1 + min over coins of dp[amount - coin]. | O(amount*coins) | O(amount) |
| 104 | [334. Increasing Triplet Subsequence](https://leetcode.com/problems/increasing-triplet-subsequence/) | Medium | Keep the smallest first and second values seen; a later larger value completes the triplet. | O(n) | O(1) |
| 105 | [343. Integer Break](https://leetcode.com/problems/integer-break/) | Medium | Break into as many 3s as possible; a remainder of 1 becomes 2+2 instead. | O(log n) | O(1) |
| 106 | [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Count frequencies, then keep a min-heap of the k most frequent values. | O(n log k) | O(n) |
| 107 | [377. Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | Medium | Ordered DP: dp[t] sums dp[t - x] over every usable number. | O(target*n) | O(target) |
| 108 | [386. Lexicographical Numbers](https://leetcode.com/problems/lexicographical-numbers/) | Medium | Walk the numbers like a preorder traversal of the digit trie, multiplying by 10 or stepping sideways. | O(n) | O(1) |
| 109 | [390. Elimination Game](https://leetcode.com/problems/elimination-game/) | Medium | Track the head, the step size and the direction; the head only moves on left passes or odd lengths. | O(log n) | O(1) |
| 110 | [393. UTF-8 Validation](https://leetcode.com/problems/utf-8-validation/) | Medium | Count the continuation bytes promised by each leading byte and consume them. | O(n) | O(1) |
| 111 | [394. Decode String](https://leetcode.com/problems/decode-string/) | Medium | Two stacks, one for repeat counts and one for the string built so far, unwound at each closing bracket. | O(n) | O(n) |
| 112 | [396. Rotate Function](https://leetcode.com/problems/rotate-function/) | Medium | From F(k) to F(k+1) every element gains the total sum except the last one, which loses n times its value. | O(n) | O(1) |
| 113 | [397. Integer Replacement](https://leetcode.com/problems/integer-replacement/) | Medium | Halve when even; when odd, step down for 3 or numbers ending in 01 and up otherwise. | O(log n) | O(1) |
| 114 | [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | Target half the total and run a 0/1 subset-sum DP from the target downwards. | O(n*t) | O(t) |
| 115 | [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Prefix sums with a hash map of how often each prefix occurred; add the count of sum - k. | O(n) | O(n) |
| 116 | [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Monotonic stack of indices with decreasing temperatures; a warmer day pops and answers them. | O(n) | O(n) |

## HackerRank — 77 problems

Difficulty: Easy (56), Medium (21)

| # | Problem | Track | Difficulty | Idea | Time | Space |
|---|---|---|---|---|---|---|
| 1 | [2D Array - DS](https://www.hackerrank.com/challenges/2d-array/problem) | Arrays | Easy | Sum every 7-cell hourglass in the 6x6 grid and keep the largest. | O(1) | O(1) |
| 2 | [Left Rotation](https://www.hackerrank.com/challenges/array-left-rotation/problem) | Arrays | Easy | A left rotation by d just prints a[(i + d) % n]. | O(n) | O(n) |
| 3 | [Arrays - DS](https://www.hackerrank.com/challenges/arrays-ds/problem) | Arrays | Easy | Print the array from the last element to the first. | O(n) | O(n) |
| 4 | [Dynamic Array](https://www.hackerrank.com/challenges/dynamic-array/problem) | Arrays | Easy | Keep a list of lists and index them with (x XOR lastAnswer) % n. | O(q) | O(q) |
| 5 | [Sparse Arrays](https://www.hackerrank.com/challenges/sparse-arrays/problem) | Arrays | Medium | Scan the list for each query string and count the matches. | O(n*q) | O(n) |
| 6 | [3D Surface Area](https://www.hackerrank.com/challenges/3d-surface-area/problem) | Implementation | Medium | Each cell contributes 2 for top and bottom plus the positive height difference with each neighbour. | O(H*W) | O(H*W) |
| 7 | [Absolute Permutation](https://www.hackerrank.com/challenges/absolute-permutation/problem) | Implementation | Medium | Impossible unless k is 0 or n is divisible by 2k; then add k in even blocks and subtract it in odd blocks. | O(n) | O(n) |
| 8 | [Almost Sorted](https://www.hackerrank.com/challenges/almost-sorted/problem) | Implementation | Medium | Find the first and last positions that differ from the sorted array, then test a single swap and a reverse. | O(n log n) | O(n) |
| 9 | [Angry Professor](https://www.hackerrank.com/challenges/angry-professor/problem) | Implementation | Easy | Count arrivals at or before zero and compare with the threshold. | O(n) | O(1) |
| 10 | [Append and Delete](https://www.hackerrank.com/challenges/append-and-delete/problem) | Implementation | Easy | Find the longest common prefix; the leftover edits must fit k with the right parity, or k may wipe the whole string. | O(n) | O(1) |
| 11 | [Apple and Orange](https://www.hackerrank.com/challenges/apple-and-orange/problem) | Implementation | Easy | Add the offset to each fruit and count the ones landing inside the house range. | O(n + m) | O(1) |
| 12 | [Beautiful Days at the Movies](https://www.hackerrank.com/challenges/beautiful-days-at-the-movies/problem) | Implementation | Easy | Count the days whose difference with their digit reversal is divisible by k. | O((j-i)*digits) | O(1) |
| 13 | [Between Two Sets](https://www.hackerrank.com/challenges/between-two-sets/problem) | Implementation | Easy | Test every candidate up to 100: it must be a multiple of all of a and divide all of b. | O(100*(n+m)) | O(1) |
| 14 | [Bigger is Greater](https://www.hackerrank.com/challenges/bigger-is-greater/problem) | Implementation | Medium | Next permutation of the characters: rightmost ascent, swap with the next larger, reverse the suffix. | O(n) | O(n) |
| 15 | [Bill Division](https://www.hackerrank.com/challenges/bon-appetit/problem) | Implementation | Easy | Compare the amount charged with half of the bill excluding the item Anna did not eat. | O(n) | O(n) |
| 16 | [Breaking the Records](https://www.hackerrank.com/challenges/breaking-best-and-worst-records/problem) | Implementation | Easy | Track the running best and worst and count each new record. | O(n) | O(1) |
| 17 | [Cats and a Mouse](https://www.hackerrank.com/challenges/cats-and-a-mouse/problem) | Implementation | Easy | The nearer cat wins; equal distances leave the mouse. | O(1) | O(1) |
| 18 | [Circular Array Rotation](https://www.hackerrank.com/challenges/circular-array-rotation/problem) | Implementation | Easy | After k right rotations the element at index i sits at (i - k mod n). | O(n + q) | O(n) |
| 19 | [Climbing the Leaderboard](https://www.hackerrank.com/challenges/climbing-the-leaderboard/problem) | Implementation | Medium | Remove duplicate ranks, then walk the pointer down as each new score is ranked. | O(n + m) | O(n) |
| 20 | [Counting Valleys](https://www.hackerrank.com/challenges/counting-valleys/problem) | Implementation | Easy | Track the altitude; every step up that returns to sea level closes one valley. | O(n) | O(1) |
| 21 | [Cut the sticks](https://www.hackerrank.com/challenges/cut-the-sticks/problem) | Implementation | Easy | Sort the sticks and print the number still standing at each distinct length. | O(n log n) | O(n) |
| 22 | [Day of the Programmer](https://www.hackerrank.com/challenges/day-of-the-programmer/problem) | Implementation | Easy | Apply the Julian leap rule before 1918, the Gregorian rule after, and hard-code the 1918 shift. | O(1) | O(1) |
| 23 | [Designer PDF Viewer](https://www.hackerrank.com/challenges/designer-pdf-viewer/problem) | Implementation | Easy | The area is the tallest letter of the word times the word length. | O(n) | O(1) |
| 24 | [Divisible Sum Pairs](https://www.hackerrank.com/challenges/divisible-sum-pairs/problem) | Implementation | Easy | Check every pair for a sum divisible by k. | O(n^2) | O(1) |
| 25 | [Drawing Book ](https://www.hackerrank.com/challenges/drawing-book/problem) | Implementation | Easy | The answer is the smaller of the page turns from the front and from the back. | O(1) | O(1) |
| 26 | [Electronics Shop](https://www.hackerrank.com/challenges/electronics-shop/problem) | Implementation | Easy | Try every keyboard and drive pair and keep the most expensive one within budget. | O(n*m) | O(1) |
| 27 | [Encryption](https://www.hackerrank.com/challenges/encryption/problem) | Implementation | Medium | Lay the letters into a rows x cols grid and read them column by column. | O(n) | O(n) |
| 28 | [Equalize the Array](https://www.hackerrank.com/challenges/equality-in-a-array/problem) | Implementation | Easy | Delete everything except the most frequent value. | O(n) | O(1) |
| 29 | [Extra Long Factorials](https://www.hackerrank.com/challenges/extra-long-factorials/problem) | Implementation | Medium | Multiply 1..n with BigInteger, which handles the huge result. | O(n^2) digits | O(n) digits |
| 30 | [Find Digits](https://www.hackerrank.com/challenges/find-digits/problem) | Implementation | Easy | Count the non-zero digits that divide the number. | O(digits) | O(1) |
| 31 | [Grading Students](https://www.hackerrank.com/challenges/grading/problem) | Implementation | Easy | Round up to the next multiple of 5 when the gap is under 3 and the grade is at least 38. | O(n) | O(1) |
| 32 | [Jumping on the Clouds: Revisited](https://www.hackerrank.com/challenges/jumping-on-the-clouds-revisited/problem) | Implementation | Easy | Walk k clouds at a time until back at the start, paying 1 energy per jump and 2 more on a thundercloud. | O(n/k) | O(1) |
| 33 | [Jumping on the Clouds](https://www.hackerrank.com/challenges/jumping-on-the-clouds/problem) | Implementation | Easy | Always jump two clouds when the landing is safe, otherwise one. | O(n) | O(1) |
| 34 | [Larry's Array](https://www.hackerrank.com/challenges/larrys-array/problem) | Implementation | Medium | A three-element rotation changes the inversion count by an even number, so the array is sortable exactly when the inversions are even. | O(n^2) | O(1) |
| 35 | [Library Fine](https://www.hackerrank.com/challenges/library-fine/problem) | Implementation | Easy | Fine by year, then month, then day, in that order of priority. | O(1) | O(1) |
| 36 | [Forming a Magic Square](https://www.hackerrank.com/challenges/magic-square-forming/problem) | Implementation | Medium | Compare the input with the eight possible 3x3 magic squares and keep the cheapest conversion. | O(1) | O(1) |
| 37 | [Minimum Distances](https://www.hackerrank.com/challenges/minimum-distances/problem) | Implementation | Easy | Remember the last index of each value and keep the smallest gap between repeats. | O(n) | O(n) |
| 38 | [Non-Divisible Subset](https://www.hackerrank.com/challenges/non-divisible-subset/problem) | Implementation | Medium | Count remainders modulo k and take the larger of each complementary pair, with at most one multiple of k. | O(n + k) | O(k) |
| 39 | [Organizing Containers of Balls](https://www.hackerrank.com/challenges/organizing-containers-of-balls/problem) | Implementation | Medium | Sort the row sums and the column sums; a solution exists only when the two multisets match. | O(n^2) | O(n) |
| 40 | [Sequence Equation](https://www.hackerrank.com/challenges/permutation-equation/problem) | Implementation | Easy | Build the inverse permutation and apply it twice for every x. | O(n) | O(n) |
| 41 | [Queen's Attack II](https://www.hackerrank.com/challenges/queens-attack-2/problem) | Implementation | Medium | Walk each of the eight directions from the queen until the board edge or an obstacle. | O(k + n) | O(k) |
| 42 | [Repeated String](https://www.hackerrank.com/challenges/repeated-string/problem) | Implementation | Easy | Count the a's in one copy, multiply by the number of full copies and add the remainder. | O(n) | O(1) |
| 43 | [Save the Prisoner!](https://www.hackerrank.com/challenges/save-the-prisoner/problem) | Implementation | Easy | The poisoned chair is (s - 1 + (m - 1) mod n) mod n + 1. | O(1) | O(1) |
| 44 | [Service Lane](https://www.hackerrank.com/challenges/service-lane/problem) | Implementation | Easy | The widest vehicle that fits each segment is the minimum width along it. | O(n*t) | O(1) |
| 45 | [Sherlock and Squares](https://www.hackerrank.com/challenges/sherlock-and-squares/problem) | Implementation | Easy | Count the perfect squares between a and b with ceil(sqrt(a)) and floor(sqrt(b)). | O(1) | O(1) |
| 46 | [Sales by Match](https://www.hackerrank.com/challenges/sock-merchant/problem) | Implementation | Easy | Count socks by colour and add up the pairs. | O(n) | O(n) |
| 47 | [Viral Advertising](https://www.hackerrank.com/challenges/strange-advertising/problem) | Implementation | Easy | Each day half the viewers like it and each liker shares it with three friends. | O(n) | O(1) |
| 48 | [The Grid Search](https://www.hackerrank.com/challenges/the-grid-search/problem) | Implementation | Medium | Try every alignment of the pattern inside the grid and compare row by row. | O(R*C*r) | O(1) |
| 49 | [The Hurdle Race](https://www.hackerrank.com/challenges/the-hurdle-race/problem) | Implementation | Easy | The potion only has to cover the tallest hurdle above the current jump. | O(n) | O(1) |
| 50 | [The Time in Words](https://www.hackerrank.com/challenges/the-time-in-words/problem) | Implementation | Medium | Handle the special minutes (0, 15, 30, 45) and otherwise read the minute count as words past or to the hour. | O(1) | O(1) |
| 51 | [Utopian Tree](https://www.hackerrank.com/challenges/utopian-tree/problem) | Implementation | Easy | Odd cycles double the height and even cycles add one. | O(n) | O(1) |
| 52 | [Minimum Loss](https://www.hackerrank.com/challenges/minimum-loss/problem) | Search | Medium | Sort the prices while keeping the original indices; the answer is the smallest rise between neighbours whose order is reversed. | O(n log n) | O(n) |
| 53 | [Pairs](https://www.hackerrank.com/challenges/pairs/problem) | Search | Medium | Put the values in a set and count how many have x + k present. | O(n) | O(n) |
| 54 | [Fraudulent Activity Notifications](https://www.hackerrank.com/challenges/fraudulent-activity-notifications/problem) | Sorting | Medium | Sliding window over a counting-sort array; the median comes from the cumulative counts. | O(n*201) | O(1) |
| 55 | [Alternating Characters ](https://www.hackerrank.com/challenges/alternating-characters/problem) | Strings | Easy | Every pair of equal neighbours costs one deletion. | O(n) | O(1) |
| 56 | [CamelCase](https://www.hackerrank.com/challenges/camelcase/problem) | Strings | Easy | One word plus every uppercase letter. | O(n) | O(1) |
| 57 | [Common Child](https://www.hackerrank.com/challenges/common-child/problem) | Strings | Medium | Longest common subsequence DP over the two strings. | O(n*m) | O(n*m) |
| 58 | [Funny String](https://www.hackerrank.com/challenges/funny-string/problem) | Strings | Easy | Compare the absolute differences of neighbours with the same differences read backwards. | O(n) | O(1) |
| 59 | [Gemstones](https://www.hackerrank.com/challenges/gem-stones/problem) | Strings | Easy | Count in how many strings each letter appears; letters in every string are the gems. | O(total) | O(1) |
| 60 | [HackerRank in a String!](https://www.hackerrank.com/challenges/hackerrank-in-a-string/problem) | Strings | Easy | Greedily match the letters of hackerrank as a subsequence of the string. | O(n) | O(1) |
| 61 | [Making Anagrams](https://www.hackerrank.com/challenges/making-anagrams/problem) | Strings | Easy | Subtract the letter counts of the two strings; the absolute differences are the deletions. | O(n + m) | O(1) |
| 62 | [Mars Exploration](https://www.hackerrank.com/challenges/mars-exploration/problem) | Strings | Easy | Compare every character with the repeating pattern SOS. | O(n) | O(1) |
| 63 | [Pangrams](https://www.hackerrank.com/challenges/pangrams/problem) | Strings | Easy | Lowercase the sentence and check that all 26 letters appear. | O(n) | O(1) |
| 64 | [Sherlock and Anagrams](https://www.hackerrank.com/challenges/sherlock-and-anagrams/problem) | Strings | Medium | Key every substring by its sorted letters and count the pairs sharing a key. | O(n^3 log n) | O(n^2) |
| 65 | [Sherlock and the Valid String](https://www.hackerrank.com/challenges/sherlock-and-valid-string/problem) | Strings | Medium | Look at the frequency of frequencies: valid when all counts are equal, or one count can be lowered or removed to make them equal. | O(n) | O(1) |
| 66 | [The Love-Letter Mystery](https://www.hackerrank.com/challenges/the-love-letter-mystery/problem) | Strings | Easy | Each mirrored pair needs the absolute difference of their letters in moves. | O(n) | O(1) |
| 67 | [Two Strings](https://www.hackerrank.com/challenges/two-strings/problem) | Strings | Easy | The answer is YES as soon as the two strings share any letter. | O(26*(n+m)) | O(1) |
| 68 | [A Very Big Sum](https://www.hackerrank.com/challenges/a-very-big-sum/problem) | Warmup | Easy | Accumulate the values in a long. | O(n) | O(1) |
| 69 | [Birthday Cake Candles](https://www.hackerrank.com/challenges/birthday-cake-candles/problem) | Warmup | Easy | Count how often the tallest candle appears. | O(n) | O(1) |
| 70 | [Compare the Triplets](https://www.hackerrank.com/challenges/compare-the-triplets/problem) | Warmup | Easy | Compare the three positions and count the wins. | O(1) | O(1) |
| 71 | [Diagonal Difference](https://www.hackerrank.com/challenges/diagonal-difference/problem) | Warmup | Easy | Sum both diagonals in one pass and print the absolute difference. | O(n^2) | O(1) |
| 72 | [Mini-Max Sum](https://www.hackerrank.com/challenges/mini-max-sum/problem) | Warmup | Easy | The four smallest sum to total minus the maximum, the four largest to total minus the minimum. | O(1) | O(1) |
| 73 | [Plus Minus](https://www.hackerrank.com/challenges/plus-minus/problem) | Warmup | Easy | Print the fraction of positive, negative and zero values. | O(n) | O(1) |
| 74 | [Simple Array Sum](https://www.hackerrank.com/challenges/simple-array-sum/problem) | Warmup | Easy | Add up the array. | O(n) | O(1) |
| 75 | [Solve Me First](https://www.hackerrank.com/challenges/solve-me-first/problem) | Warmup | Easy | Return the sum of the two numbers. | O(1) | O(1) |
| 76 | [Staircase](https://www.hackerrank.com/challenges/staircase/problem) | Warmup | Easy | Print each row as n-i spaces followed by i hashes. | O(n^2) | O(1) |
| 77 | [Time Conversion](https://www.hackerrank.com/challenges/time-conversion/problem) | Warmup | Easy | Add 12 hours for PM except at noon and reset 12 AM to 00. | O(1) | O(1) |

---

Solved and written by **Ashraf Alrashidi** — [GitHub](https://github.com/Ashraf-AlRashidi).
