class Node {
    int row;
    int col;
    int num;

    Node(int row,int col,int num) {
        this.row=row;
        this.col=col;
        this.num=num;
    }
}
class Solution {
    int ROWS;
    int COLS;
    public int minPathSum(int[][] grid) {

        /**
        Here we have to have a new array which will track the path sum
        so we have to go through each and every path and keep a state of the path sum
        We will do BFS with the path sum we will have a priorityQueue BFS        
        */

        ROWS= grid.length;
        COLS= grid[0].length;

        int[][] path = new int[ROWS][COLS];

        //initilize the array with the INF
        for(int[] p: path) {
            Arrays.fill(p,Integer.MAX_VALUE);
        }

        path[0][0] = grid[0][0];

        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.num,b.num));

        pq.offer(new Node(0,0,grid[0][0]));

        int[][] directions = new int[][]{{1,0},{0,1}};

        while(!pq.isEmpty()) {
            Node node = pq.poll();

            int row = node.row;
            int col = node.col;
            int value = node.num;

            if(path[row][col]<value) {
                continue; // basically u jkust ignore it since we have a smaller value;
            }

            for(int[] dir: directions) {
                int newRow = row+dir[0];
                int newCol= col+dir[1];

                if(isValid(newRow,newCol)) {
                    if(path[newRow][newCol]>value+grid[newRow][newCol]) {
                        int newValue = value+grid[newRow][newCol];
                        path[newRow][newCol] = newValue;
                        pq.offer(new Node(newRow,newCol,newValue));
                    }
                }
            }
        }

        return path[ROWS-1][COLS-1];
    }

    public boolean isValid(int row,int col) {
        if(row>=ROWS || row<0 || col>=COLS || col<0) {
            return false;
        }

        return true;
    }
}