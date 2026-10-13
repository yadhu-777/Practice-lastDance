class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        if(arr.length == 1) return new int[]{-1};
        int arr2[] = new int[n];
        arr2[n-1] = -1;

        int i = n-1;
        int j = n-1;
        int k = n-2;

        while(k>=0){
            if(arr[i]>=arr2[j]){
                arr2[k] = arr[i];
                k--;
            }else{
                arr2[k] = arr2[k+1];
                k--;
            }
            i--;
            j--;
        }


      
       return arr2;
        
    }
}