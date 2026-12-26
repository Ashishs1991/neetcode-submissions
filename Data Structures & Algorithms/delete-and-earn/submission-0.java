class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;

        for(int i: nums) {
            max = Math.max(max,i);
        }

        int[] points = new int[max+1];
        int[] memo = new int[max + 1];
        Arrays.fill(memo, -1);
        // we need this pre processing
        // So if we have duplicates we can add them already in that 
        for(int num: nums) {
            points[num]+=num;
        }

        return solve(points,max,memo);
    }

    public int solve(int[] points,int i,int[] memo) {
        if(i<0) {
            return 0;
        }

        if(memo[i]!=-1) return memo[i];
        int notPick = solve(points,i-1,memo);
        int pick = points[i] + solve(points,i-2,memo);

        return memo[i]= Math.max(pick,notPick);
    }
}
