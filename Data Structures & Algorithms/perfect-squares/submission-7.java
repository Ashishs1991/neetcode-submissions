class Solution {

    public int numSquares(int n) {

        Integer[] memo = new Integer[n + 1];

        return helper(n, memo);
    }

    public int helper(int target, Integer[] memo) {

        if (target == 0) {
            return 0;
        }

        if (memo[target] != null) {
            return memo[target];
        }

        int min = Integer.MAX_VALUE;

        for (int i = 1; i * i <= target; i++) {

            int pick = 1 + helper(target - i * i, memo);

            min = Math.min(min, pick);
        }

        return memo[target] = min;
    }
}