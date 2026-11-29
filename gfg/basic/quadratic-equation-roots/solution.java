class Solution {
  public ArrayList<Integer> quadraticRoots(int a, int b, int c) {
    // code here
    ArrayList<Integer> res = new ArrayList<>();
    long d = (long)b * b - 4L * a * c;
    if (d < 0) {
      res.add(-1);
      return res;
    }
    double sq = Math.sqrt(d);
    double r1 = (-b + sq) / (2.0 * a);
    double r2 = (-b - sq) / (2.0 * a);
    int f1 = (int)Math.floor(r1);
    int f2 = (int)Math.floor(r2);
    res.add(Math.max(f1, f2));
    res.add(Math.min(f1, f2));
    return res;
  }
}