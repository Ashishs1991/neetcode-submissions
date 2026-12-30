class Solution {
    public int lastStoneWeightII(int[] stones) {
        //1,2,3,4,5,6
        //1,2,3,4,1 
        int totalSum = 0;

        for(int i: stones) {
            totalSum+=i;
        }

        // we have to find the subset of the sum 
        //closest to totalSum/2
        Integer[][] memo = new Integer[stones.length][totalSum];
        return totalSum - 2 * helper(totalSum/2,stones,0,memo);
    }

    public int helper(int target,int[] stones,int index,Integer[][] memo) {
        if(index>= stones.length) {
            return 0;
        }

        if(target<0) return 0;

        if(memo[index][target]!=null) return memo[index][target];

        int notPick = helper(target,stones,index+1,memo);

        int pick =0;

       if(stones[index]<=target) {
        pick = stones[index] + helper(target-stones[index],stones,index+1,memo);
       }

        return memo[index][target] = Math.max(pick,notPick);
    }
}