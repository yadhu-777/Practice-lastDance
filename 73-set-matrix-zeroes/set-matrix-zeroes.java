class Solution {
    public void setZeroes(int[][] matrix) {

        boolean isRowZero = false;
        boolean isColZero = false;
        int n = matrix.length;
        int m = matrix[0].length;
        for(int i = 0;i<m;i++){
            if(matrix[0][i]==0) {
                isRowZero = true;
                 break;
            }
        }
        for(int i = 0;i<n;i++){
            if(matrix[i][0]==0){
                isColZero = true;
                 break;

            } 
        }

        for(int i = 1;i<n;i++){
            for(int j = 1;j<m;j++){
                if(matrix[i][j]== 0){
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for(int i = 1;i<n;i++){
            for(int j = 1;j<m;j++){
                if(matrix[i][0] == 0 || matrix[0][j] == 0){
                    matrix[i][j]  = 0;

                    
                }
            }
        }


        if(isRowZero){
            for(int i = 0;i<m;i++){
                matrix[0][i] = 0;
            }
        }
         if(isColZero){
            for(int i = 0;i<n;i++){
                matrix[i][0] = 0;
            }
        }
    }
}