class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        
        //iterate through array
        for(int i = 0; i < prices.length; i++){
            int profitToday = prices[i] - minPrice;

            maxProfit = Math.max(profitToday, maxProfit);

            if(prices[i] < minPrice){
                minPrice = prices[i];
            }
        }
            
            return maxProfit;        
    }
}
