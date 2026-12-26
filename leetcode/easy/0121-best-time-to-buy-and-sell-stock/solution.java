class Solution {
    public int maxProfit(int[] prices) {
        int minP = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int p : prices) {
            if (p < minP) {
                minP = p;
            } else if (p - minP > maxProfit) {
                maxProfit = p - minP;
            }
        }

        return maxProfit;
    }
}