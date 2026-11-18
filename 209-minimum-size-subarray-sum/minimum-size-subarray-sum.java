class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int right = 0;
        int left = 0;
        int sum = 0;
        int n = nums.length;
        int minLength = Integer.MAX_VALUE;
boolean checked = false;
        while(right<n){

            sum+=nums[right];
        

        

            while(left<=right && sum>= target){
                 minLength = Math.min(minLength, right - left + 1);
                sum-=nums[left];
                left++;
            }

    if(sum >= target){
        checked = true;
                minLength = Math.min(minLength,right-left+1);

            }
                right++; 
        }
     return  minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}