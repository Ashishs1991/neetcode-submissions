class Solution {
    public int combinationSum4(int[] nums, int target) {
        return helper(nums,target,0,new Integer[nums.length][target+1]);
    }

    public int helper(int[] nums,int target,int index,Integer[][] memo) {
        if(target==0) {
            return 1;
        }

        if(index>=nums.length) {
            return 0;
        }

        if(memo[index][target]!=null) return memo[index][target];
        int count = 0;
        for(int i=0;i<nums.length;i++) {
            if(target>= nums[i]) {
                count+= helper(nums,target-nums[i],i,memo);
            }
        }

        return memo[index][target] = count;
    }
}