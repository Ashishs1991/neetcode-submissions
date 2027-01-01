class Solution {
    public boolean stoneGame(int[] piles) {
        //int left and int right 
        int n = piles.length;
        int left = 0;
        int right =n-1;

        return helper(piles,left,right,new Integer[n][n])>0;
    }


    public int helper(int[] piles,int left,int right,Integer[][] memo) {
        if(left>right) {
            return 0;
        }

        if(memo[left][right]!=null) return memo[left][right];

        int pickLeft = piles[left] - helper(piles,left+1,right,memo);
        int pickRight= piles[right] - helper(piles,left,right-1,memo);

        return memo[left][right] = Math.max(pickLeft,pickRight);
    }
}