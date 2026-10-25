class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
       int start = 0, mid = 0,end = n-1;

       while(mid<=end){
        if(nums[mid]==0){
            int temp = nums[start];
            nums[start] = nums[mid];
            nums[mid] = temp;
            mid++;
            start++;
        }else if(nums[mid] == 1){
            mid++;
        }else{
            int temp = nums[end];
            nums[end] = nums[mid];
            nums[mid] = temp;
            end--;
        }
       }
    }
}