class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int profit=0;
        for(int sell=0;sell<prices.length;sell++){
            buy=Math.min(buy,prices[sell]);
            profit=Math.max(profit,prices[sell]-buy);
        }
        return profit;
    }
}
