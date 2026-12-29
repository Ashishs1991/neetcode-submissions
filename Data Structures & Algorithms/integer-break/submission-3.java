class Solution {

    public int integerBreak(int n) {

        Integer[][] memo = new Integer[n + 1][3];

        return helper(n, 0, memo);
    }

    public int helper(int target, int count, Integer[][] memo) {

        if (target == 0) {
            return count >= 2 ? 1 : 0;
        }

        if (memo[target][count] != null) {
            return memo[target][count];
        }

        int max = 0;

        for (int i = 1; i <= target; i++) {

            int pick = i * helper(
                target - i,
                Math.min(count + 1, 2),
                memo
            );

            max = Math.max(max, pick);
        }

        return memo[target][count] = max;
    }
}