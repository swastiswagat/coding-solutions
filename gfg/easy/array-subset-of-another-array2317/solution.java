
class Solution {
  public boolean isArrayPresent(int a[], int b[]) {
    // code here
    HashMap<Integer, Integer> freq = new HashMap<>();
    for (int num : a) {
      freq.put(num, freq.getOrDefault(num, 0) + 1);
    }
    for (int num : b) {
      int count = freq.getOrDefault(num, 0);
      if (count == 0) {
        return false;
      }
      freq.put(num, count - 1);
    }
    return true;
  }
}
