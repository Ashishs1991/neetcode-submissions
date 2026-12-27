class Solution {
    public boolean canPartition(int[] nums) {
        //if the totalSum%2 !=0 than false

        int total =0 ;
        for(int num: nums) {
            total+=num;
        }

        if(total%2!=0) return false;
        Boolean[][] memo = new Boolean[nums.length][total/2+1];

        return helper(nums,total/2,0,memo);
    }

    public boolean helper(int[] nums,int target,int index,Boolean[][] memo) {
        if(target==0) {
            return true;
        }
        if(index>=nums.length || target<0) return false;

        if(memo[index][target]!=null) return memo[index][target];

        
        boolean notPick = helper(nums,target,index+1,memo);

        boolean pick = helper(nums,target-nums[index],index+1,memo);


        return memo[index][target] =  pick || notPick;
    }
}
