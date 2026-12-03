class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        //System.out.println(row + " "+  col);

        for(int r = 0; r<row; r++){
            for(int c = 0; c<col; c++){
                if (matrix[r][c] == target){
                    return true;
                }
            }
        }
        return false;
    }
}
