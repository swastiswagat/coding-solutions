class Solution {
    public void mergeArrays(int a[], int b[]) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        
        for (int i = 0; i < a.length; i++) {
            res.add(a[i]);
        }
        
        for (int i = 0; i < b.length; i++) {
            res.add(b[i]);
        }
        
        Collections.sort(res);
        
        for (int i = 0; i < a.length; i++) {
            a[i] = res.get(i);
        }
        for (int i = 0; i < b.length; i++) {
            b[i] = res.get(a.length + i);
        }
        
    }
}
