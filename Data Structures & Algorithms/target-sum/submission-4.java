class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        if (target < -total || target > total) {
            return 0;
        }

        Integer[][] memo = new Integer[nums.length][2 * total + 1];

        return helper(nums, target, 0, 0, total, memo);
    }

    private int helper(
        int[] nums, int target, int index, int sum,
        int offset, Integer[][] memo
    ) {
        if (index == nums.length) {
            return sum == target ? 1 : 0;
        }

        int column = sum + offset;

        if (memo[index][column] != null) {
            return memo[index][column];
        }

        int add = helper(
            nums, target, index + 1, sum + nums[index], offset, memo
        );
        int subtract = helper(
            nums, target, index + 1, sum - nums[index], offset, memo
        );

        return memo[index][column] = add + subtract;
    }
}