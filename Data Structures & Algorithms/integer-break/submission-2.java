class Solution {
    public int integerBreak(int n) {

        //do an intenational split

        Integer[] memo = new Integer[n+1];
        int max = 0;

        for(int i=1;i<n;i++) {
            int pick = i* helper(n-i,memo);
            max = Math.max(max,pick);
        }

        return max;
    }

    public int helper(int target, Integer[] memo) {
        if(target==0) {
            return 1;
        }

        if(memo[target]!=null) return memo[target];
        int max =0;

        for(int i=1;i<=target;i++) {
            int pick = i* helper(target-i,memo);
            max = Math.max(max,pick);
        }

        return memo[target] = max;
    }
}