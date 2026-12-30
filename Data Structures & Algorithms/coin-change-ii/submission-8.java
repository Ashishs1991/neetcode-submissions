class Solution {
    public int change(int amount, int[] coins) {
        Integer[][] memo = new Integer[coins.length][amount+1];
        return helper(amount,coins,0,memo);
        
    }

    public int helper(int amount, int[] coins, int index,Integer[][] memo) {
        if(amount==0) {
            return 1;
        }

        if(memo[index][amount]!=null) return memo[index][amount];

        int count = 0;
        for(int i=index;i<coins.length;i++) {
            if(amount>=coins[i]) {
                count+=helper(amount-coins[i],coins,i,memo);
            }
        }

        return memo[index][amount]= count;
    }
}
