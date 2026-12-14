class Solution {
    public int splitArray(int[] nums, int k) {
        int low = Integer.MIN_VALUE;
        int high = 0;

        for(int i : nums){
            low = Math.max(low,i);
            high+=i;
        }

        while(low<=high){
            
            int mid = low+(high - low)/2;
            if(helperFunc(mid,nums,k)){
                high = mid-1;
            }else{
                low = mid+1;
            }


        }

return low;
    }

    private boolean helperFunc(int val,int[] nums,int k){
        int sum = 0;
        int count = 1;

        for(int i : nums){
            sum+=i;
            if(sum>val){
                count++;
                sum = i;
            }
        }
        if(count>k) return false;

        return true;

    }
}