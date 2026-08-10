class Solution {
    public int maxProfit(int[] prices) {
        
        if(prices == null || prices.length == 0) return 0;

        int buy = 0;
        int sell = 1;
        int maxProfit = 0;

        while(sell < prices.length){
            if(prices[sell] < prices[buy]){
                buy = sell;                
            }else{
                maxProfit = Math.max(maxProfit, prices[sell] - prices[buy]);
            }
            sell++;
        }
        return maxProfit;
    }
}
