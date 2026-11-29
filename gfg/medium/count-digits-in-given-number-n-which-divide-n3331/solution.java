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