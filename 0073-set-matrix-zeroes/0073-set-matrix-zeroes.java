class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean firstRowZero = false;
        boolean firstColumnZero = false;
        for(int i = 0; i < n; i++){
            if(matrix[0][i] == 0) firstRowZero = true;
        }
        for(int j = 0; j < m; j++){
            if(matrix[j][0] == 0) firstColumnZero = true;
        }
        for(int r = 1; r < m; r++){
            for(int c = 1; c < n; c++){
                if(matrix[r][c] == 0){
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }
        for (int r = 1; r < m; r++) {
        for (int c = 1; c < n; c++) {
            if (matrix[r][0] == 0 || matrix[0][c] == 0) {
                matrix[r][c] = 0;
            }
        }
    }
    if (firstRowZero) {
        for (int c = 0; c < n; c++) matrix[0][c] = 0;
    }
    if (firstColumnZero) {
        for (int r = 0; r < m; r++) matrix[r][0] = 0;
    }
    }
}