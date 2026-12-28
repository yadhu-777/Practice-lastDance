class Solution {
    public int[] findPeakGrid(int[][] mat) {
     int n = mat.length;
     int m = mat[0].length;

     int start = 0;
     int end = m-1;
     while(start<=end){
        int mid = (start+end)/2;
        int indx = helperFunc(mid,mat,n);
        int left = (mid-1>=0)? mat[indx][mid-1] : -1;
        int right = (mid+1<m)? mat[indx][mid+1]:-1;
        if((left<mat[indx][mid] && mat[indx][mid]>right)){
            return new int[]{indx,mid};
        }else if(left >(mat[indx][mid])){
            end = mid-1;
        }else{
            start = mid+1;
        }
       
     }   
      return new int[]{-1,-1};
    }
    private int helperFunc(int val , int[][]mat,int n){
        int max = 0;
        int maxIndex = 0;
        int indx = -1;
        for(int i  = 0;i<n;i++){
            max = Math.max(mat[i][val],max);
            if(maxIndex<max){
                maxIndex = max;
                indx = i;
            }
        }
        return indx;
    }
}