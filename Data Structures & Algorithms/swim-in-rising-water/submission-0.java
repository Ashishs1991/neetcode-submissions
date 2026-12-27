class Node {
    int row;
    int col;
    int time;

    Node(int row,int col,int time) {
        this.row= row;
        this.col= col;
        this.time= time;
    }
}
class Solution {
    int ROWS;
    int COLS;
    public int swimInWater(int[][] grid) {
        
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.time,b.time));

        int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

        ROWS = grid.length;
        COLS = grid[0].length;
        int[][] time = new int[ROWS][COLS];

        for (int[] row : time) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        pq.offer(new Node(0,0,grid[0][0]));
        time[0][0] = grid[0][0];

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int row = node.row;
            int col = node.col;
            int nodeTime = node.time;

            //no need to go to this path
            if(nodeTime>time[row][col]) {
                continue;
            }

            //destinationr eached
            if(row==ROWS-1 && col == COLS-1) {
                return nodeTime;
            }


            for(int[] dirs: directions) {
                int newRow = row+dirs[0];
                int newCol = col+dirs[1];

                if(inValidRowCol(newRow,newCol)) {
                    int newNodeTime = Math.max(nodeTime, grid[newRow][newCol]);

                    if(time[newRow][newCol]>newNodeTime) {
                        time[newRow][newCol] = newNodeTime;

                        pq.offer(new Node(newRow,newCol,newNodeTime));
                    }
                }
            }
        }
        return -1;
    }


    public boolean inValidRowCol(int row,int col) {
        if(row<0 || row>=ROWS || col<0 || col>=COLS) return false;
        return true;
    }
}
