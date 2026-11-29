package Arrays.LeetCode;

public class BestTimeToBuyAndSellStock
{
    public int maxProfit(int[] prices)
    {
        int mx=0;
        int mn=prices[0];
        for(int i=1;i<prices.length;i++)
        {
            if(prices[i]<mn)
            {
                mn = prices[i];
            }
            int profit = prices[i] - mn;
            if(profit>mx)
            {
                mx = profit;
            }
        }        
        return mx;   
    }
}