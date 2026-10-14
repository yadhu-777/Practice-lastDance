class Solution {
    public int[] rearrangeArray(int[] nums) {
        int posIndx = 0;
        int negIndx = 1;
        int n = nums.length;
        int arr[] = new int[n];

        for(int i = 0;i<n;i++){
            if(nums[i]>0){
                arr[posIndx] = nums[i];
                posIndx+=2;

                
            }else{
                 arr[negIndx] = nums[i];
                negIndx+=2;
            }
        }
        return arr;
    }
}