class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int profit;
        int minPrice = prices[0];
        int max = 0; 

        for (int i = 0; i < prices.length; i++)
        {
            if (prices[i] < minPrice) minPrice = prices[i];
            profit = prices[i] - minPrice;
            if (profit > max) max = profit;
        }

        return max;
    }
}
