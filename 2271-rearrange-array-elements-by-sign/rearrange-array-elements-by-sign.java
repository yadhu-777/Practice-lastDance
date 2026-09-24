class Solution {
    public int[] rearrangeArray(int[] nums) {
        int posInd = 0;
        int negIndx  = 0;
        int i = 0;
        int j = 0;
        int[] arr = new int[nums.length];

        int k = 0;

        while(i<nums.length/2 || j<nums.length/2 ){

            if(nums[k]>0){
                arr[i*2] = nums[k];
                i++;
            }else{
                arr[(j*2)+1] = nums[k];
                j++;
            }
            k++;
        }

       
        return arr;




    }
}