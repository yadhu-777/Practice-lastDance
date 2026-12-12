class Solution {
    public int findKthPositive(int[] arr, int k) {
        int prev = 0;
        for(int i : arr){
            int missing = i-prev-1;
             


            if(k<=missing){
                return k+prev;
            }
                  prev = i;
            k-=missing;
         
        }
        return prev+k;
    }
}