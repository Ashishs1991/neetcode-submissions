class Solution {
    int ROWS;
    int COLS;
    int[] rowCount;
    int[] colCount;

    public int countServers(int[][] grid) {
        ROWS = grid.length;
        COLS = grid[0].length;

        rowCount= new int[ROWS];
        colCount= new int[COLS];

        int count =0;
        //build row count and col count 
        for(int row=0;row<ROWS;row++) {
            for(int col=0;col<COLS;col++) {
                if(grid[row][col]==1) {
                   rowCount[row]++;
                   colCount[col]++;
                }
            }
        }

        for(int row=0;row<ROWS;row++) {
            for(int col=0;col<COLS;col++) {
                if(grid[row][col]==1 && (rowCount[row]>1 || colCount[col]>1)) {
                   count++;
                }
            }
        }


        return count;
    }
}