class Solution {
    public int maxSubArray(int[] nums) {


        int runningSum =nums[0];
        int maxSum = nums[0];

        //Either i can exlude or include the num;
        //if i exclude than i have to subtract the sumTillNow from the running sum
        // we will exclude only when the the running sum decreases.

        for(int i=1;i<nums.length;i++) {
            runningSum = Math.max(nums[i], runningSum + nums[i]);
            maxSum = Math.max(maxSum,runningSum);
        }
        

        return maxSum;
    }
}
