class Solution {
    public int[] searchRange(int[] nums, int target) {
         int n = nums.length;
    int lowerBound = getLowerBound(nums,0,n-1,target);
    int upperBound = getUpperBound(nums,0,n-1,target);
    return new int[]{lowerBound,upperBound};
    }
     public int getLowerBound(int[] nums,int start,int end,int target){

        int low = start;
        int high = end;
        int ind = -1;

        while(low<=high){

            int mid = (low+high)/2;

            if(nums[mid]>=target){
               if(nums[mid] == target){
                 ind = mid;
               }
                high = mid-1;

            }else{
                low = mid+1;
            }
        }
        return ind;
    }
     public int getUpperBound(int[] nums,int start,int end,int target){

        int low = start;
        int high = end;
        int ind = -1;

        while(low<=high){

            int mid = (low+high)/2;

            if(nums[mid]<=target){
             if(nums[mid]== target){
                   ind = mid;
             }
                low = mid+1;

            }else{
                high = mid-1;
            }
        }
        return ind;
    }
}