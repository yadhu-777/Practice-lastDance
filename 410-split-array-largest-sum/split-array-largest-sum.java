class Solution {
    public int splitArray(int[] nums, int k) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int ans = 0;
      

        for(int i : nums){
            sum+=i;
            max = Math.max(max,i);
        }


        int start = max;
        int end = sum;

        while(start<=end){
            int mid = start+(end-start)/2;

            if(helperFunc(mid,nums,k)){
ans = mid;
end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return  ans;
    }

    private boolean helperFunc(int val,int[] nums,int k){
int sum = 0;
int painters = 1;
        for(int i = 0;i<nums.length;i++){
            sum+=nums[i];
            if(sum>val){
                painters++;
                sum = nums[i];
            }
            if(painters>k) return false;

        }
        return true;
    }
}