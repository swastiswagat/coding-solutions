class Solution {
    public int smallestEqual(int[] nums) {
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (i % 10 == nums[i]) {
                res.add(i);
            }
        }
        if (res.isEmpty()) {
            return -1;
        }
        return res.get(0);
    }
}