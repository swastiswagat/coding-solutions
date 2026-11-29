# Digits in N that Divide it

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **non-negative**  integer  **s**  represented as a string, count the number of digits in s that divide the number represented by s.

A digit is considered valid only if it is non-zero and the number represented by s is  **divisible**  by that digit.

If a digit appears multiple times in s, each occurrence should be counted separately.

 **Examples:** 

```
Input: s = "35"
Output: 1
Explanation: The digit 5 divides 35, but the digit 3 does not. So the answer is 1.
```

```
Input: s = "1122324"
Output: 7
Explanation: Every digit in "1122324" divides 1122324. So the answer is 7.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T17:58:54.108Z  

```java
class Solution {
  public int divisibleByDigits(String s) {
    // code here
    int[] freq = new int[10];
    for (int i = 0; i < s.length(); i++) {
      freq[s.charAt(i) - '0']++;
    }
    int ans = 0;
    for (int d = 1; d <= 9; d++) {
      if (freq[d] == 0)
        continue;
      int rem = 0;
      for (int i = 0; i < s.length(); i++) {
        rem = (rem * 10 + (s.charAt(i) - '0')) % d;
      }
      if (rem == 0)
        ans += freq[d];
    }
    return ans;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-digits-in-given-number-n-which-divide-n3331/1)