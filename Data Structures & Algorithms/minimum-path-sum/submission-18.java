class Solution {
    int ROWS;
    int COLS;
    public int minPathSum(int[][] grid) {
        int ROWS = grid.length;
        int COLS= grid[0].length;

        int[][] dp = new int[ROWS][COLS];

        // for(int[] d : dp ) {
        //     Arrays.fill(d,Integer.MAX_VALUE);
        // }

        dp[0][0] = grid[0][0];

        // calculate the firsd Row 
        for (int j = 1; j < COLS; j++) {
            dp[0][j] = grid[0][j] + dp[0][j-1];
        }
        
        //calculate the firt col 
        for (int i = 1; i < ROWS; i++) {
            dp[i][0] = grid[i][0] + dp[i-1][0];
        }

        

        for(int i=1;i<ROWS;i++) {
            for(int j=1;j<COLS;j++) {
                //either i can come from up right r-1 or c-1
                dp[i][j] = grid[i][j] + Math.min(dp[i-1][j],dp[i][j-1]);
            }
        }
        

        return dp[ROWS-1][COLS-1];
    }


    public boolean isValid(int r,int c) {
        if(r>=ROWS || r<0 || c>=COLS || c<0) return false;
        return true;
    }
}