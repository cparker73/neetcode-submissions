class Solution 
{
    int profit;
    int max = 0; 

    public int maxProfit(int[] prices) 
    {
        for (int i = 0; i < prices.length; i++)
        {
            for (int j = i + 1; j < prices.length; j++)
            {
                profit = prices[j] - prices[i];
                if (profit > max) max = profit;
            }
        }

        return max;
    }
}
