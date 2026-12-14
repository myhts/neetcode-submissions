class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int bestPrice = 0;
        for(int i = 1; i < prices.length; i++) {
            if (prices[i] < prices[l]) {
                l = i;
            } else {
                bestPrice = Math.max(bestPrice, prices[i] - prices[l]);
            }
        }
        return bestPrice;
    }
}
