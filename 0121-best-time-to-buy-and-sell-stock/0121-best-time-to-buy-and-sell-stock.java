class Solution {
    public int maxProfit(int[] prices) {
        int currentprice=0;
        int profit=0;
        int maxprofit=0;
        int buyingprice=prices[0];
        for(int i=0;i<prices.length;i++){
            currentprice=prices[i];
            if(currentprice<=buyingprice){
                buyingprice=currentprice;
            }
            profit=currentprice-buyingprice;

            if(profit>=maxprofit){
                maxprofit=profit;
            }
        }
        return maxprofit;
    }
}