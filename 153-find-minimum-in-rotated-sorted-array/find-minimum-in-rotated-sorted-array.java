class Solution {
    public int findMin(int[] nums) {

        int n = nums.length;
        int start = 0;
        int end = n-1;
        int val = Integer.MAX_VALUE;


        while(start<=end){

            int mid = (start+end)/2;
            if(nums[start]<=nums[end]){
                val = Math.min(val,nums[start]);
                break;
            }

            if(nums[start]<=nums[mid]){
                val = Math.min(val,nums[start]);
                start = mid+1;

            }else{
                val = Math.min(val,nums[mid]);
                end = mid-1;

            }
        }
        return val;

        
    }
}