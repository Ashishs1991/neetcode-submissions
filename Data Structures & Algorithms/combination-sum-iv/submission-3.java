class Solution {
    public int combinationSum4(int[] nums, int target) {
        return helper(nums,target,new Integer[target+1]);
    }

    public int helper(int[] nums,int target,Integer[]memo) {
        if(target==0) {
            return 1;
        }

        if(memo[target]!=null) return memo[target];
        int count = 0;
        for(int i=0;i<nums.length;i++) {
            if(target>= nums[i]) {
                count+= helper(nums,target-nums[i],memo);
            }
        }

        return memo[target] = count;
    }
}