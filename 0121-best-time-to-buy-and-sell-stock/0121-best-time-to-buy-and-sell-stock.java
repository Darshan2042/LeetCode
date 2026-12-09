class Solution {
    public int maxProfit(int[] prices) {
        int curr = prices[0];
        int max = 0;
        for(int i=1; i<prices.length; i++){
            int cost = prices[i] - curr;
            if(cost > max){
                max = cost;
            }

            if(curr > prices[i]){
                curr = prices[i];
            }
        }
        return max;
    }
}