class Solution {
    public int maxProfit(int[] prices) {
        int price = prices[0];
        int max = 0;
        for(int i=0; i<prices.length; i++){
            int cost = prices[i] - price;
            if(cost > max){
                max = cost;
            }
            if(prices[i] < price){
                price = prices[i];
            }
        }
        return max;
    }
}