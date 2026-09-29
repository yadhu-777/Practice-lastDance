class Solution {
    public void setZeroes(int[][] matrix) {

        boolean firstRow  = false;
        boolean fristCol = false;

        int n = matrix.length;
        int m = matrix[0].length;

        for(int i =0;i<n;i++){
            if(matrix[i][0]== 0){
                firstRow =  true;
            }
        } 
        for(int i =0;i<m;i++){
            if(matrix[0][i]== 0){
                fristCol =  true;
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
                    matrix[i][j]= 0;


                }
            }
        }

        for(int i = 0;i<n;i++){
            if(firstRow == true){
                matrix[i][0] = 0;
            }
        }
         for(int i = 0;i<m;i++){
            if(fristCol == true){
                matrix[0][i] = 0;
            }
        }


        
    }
}