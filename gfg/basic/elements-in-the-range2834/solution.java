class Solution {
  public boolean checkElements(int start, int end, int[] arr) {
    // code here
    int len = end - start + 1;
    boolean[] seen = new boolean[len];
    int count = 0;

    for (int x : arr) {
      if (x >= start && x <= end && !seen[x - start]) {
        seen[x - start] = true;
        count++;
      }
    }
    return count == len;
  }
}