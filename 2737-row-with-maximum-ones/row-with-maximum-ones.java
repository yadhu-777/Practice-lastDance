class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
           int n = mat.length;
        int n2 = mat[0].length;
        int maxIndx = 0;
          int maxCount = 0;

        for(int i = 0;i<n;i++){
            int count = 0;
            for(int j = 0;j<n2;j++){
                if(mat[i][j]==1){
                    count++;
                }

            }
          
            if(maxCount<count){
                maxCount = count;
                maxIndx = i;
            }

        }
        return new int[]{maxIndx,maxCount};
       
    }
}