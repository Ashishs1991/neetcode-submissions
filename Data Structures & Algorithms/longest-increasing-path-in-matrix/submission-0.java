class Solution {
    int ROWS;
    int COLS;
    int[][] dist;
    int[][] directions;
    public int longestIncreasingPath(int[][] matrix) {
        ROWS = matrix.length;
        COLS = matrix[0].length;
        dist = new int[ROWS][COLS];
        directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

        int max = 0;

        //than from the dist array we get the max;
        for(int r=0;r<ROWS;r++) {
            for(int c=0;c<COLS;c++) {
                max = Math.max(max,dfs(matrix,r,c));
            }
        }

        return max;       
    }


    public int dfs (int[][] matrix,int row,int col) {
        // we have already visited the cell once in the DFS
        if(dist[row][col]!=0) {
            return dist[row][col];
        }
        
        int max =1;
        for(int[] dir : directions) {
            int newRow = row+dir[0];
            int newCol = col+dir[1];

            if(isValid(newRow,newCol) && matrix[newRow][newCol] > matrix[row][col]) {
                int length = 1 + dfs(matrix,newRow,newCol);
                max = Math.max(max,length);
            }
        }

        return dist[row][col]= max;
    }

    public boolean isValid(int row,int col) {
        if(row>=ROWS || row<0 || col>=COLS || col<0) return false;
        return true;
    }
}
