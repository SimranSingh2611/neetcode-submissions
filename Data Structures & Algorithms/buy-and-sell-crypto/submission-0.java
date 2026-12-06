class Solution {
    public int maxProfit(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = Integer.MIN_VALUE;

        for(int i=0; i<prices.length; i++) {
            int price = prices[i];
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, (price-minPrice));
        }
        
        return maxProfit;
    }
}
