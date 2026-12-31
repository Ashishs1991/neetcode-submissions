class Solution {
    public int minOperations(int[][] grid, int x) {
        int[] nums = new int[grid.length*grid[0].length];
        int baseMod = grid[0][0] % x;
        int index=0;
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Step 1: Check if all cells share the same remainder mod x
                if (grid[i][j] % x != baseMod) {
                    return -1;
                }
                nums[index++] = grid[i][j];
            }
        }

        Arrays.sort(nums);
        int median = nums[nums.length / 2];

        // Step 3: Sum the number of x-sized steps to reach the median
        int operations = 0;
        for (int num : nums) {
            operations += Math.abs(num - median) / x;
        }

        return operations;

    }
}
