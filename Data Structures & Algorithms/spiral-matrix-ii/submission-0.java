class Solution {
    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int left =0;
        int right=n-1;
        int top =0;
        int bottom=n-1;
        int val =1;

        while(left<=right) {
            //Fill every value in the top row
            for(int c= left;c<=right;c++) {
                result[top][c] = val++;
            }
            top++;
            //fill every value in the bondary
            for(int r=top;r<=bottom;r++) {
                result[r][right]=val++;
            }
            right--;

            //fill the bottom bonadary
            for(int c=right;c>=left;c--) {
                result[bottom][c]= val++;
            }
            bottom--;
            for(int r=bottom;r>=top;r--) {
                result[r][left]=val++;
            }
            left++;
        }
             return result;
    }
}