class Solution {
    public int maxProfit(int[] prices) {
        
        //hold ->1 notHold -> 0
        Integer[][] memo = new Integer[prices.length][2];

        return helper(prices,0,0,memo);
    }


    public int helper(int[] prices,int day,int hold,Integer[][] memo) {
        if(day>=prices.length) {
            return 0;
        }
        
        if(memo[day][hold]!=null) return memo[day][hold];

        int skipBuying = helper(prices,day+1,hold,memo);

        int buy=0;

        if(hold==0) {
            buy = -prices[day]+helper(prices,day+1,1,memo);
        }else {
            buy = prices[day] + helper(prices,day+2,0,memo);
        }

        return memo[day][hold] = Math.max(skipBuying,buy);
    }
}
