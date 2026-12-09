class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max2 = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i : nums){
            max2 = Math.max(max2,i);
        }
        int start = 1;
        int end = max2;

        while(start<=end){
            int mid = start+(end-start)/2;
            int val = helperFunc(mid,nums,threshold);
            if(val == 1){
                   min = Math.min(min,mid);
                      end = mid-1; 
                 
            }else{
                start = mid+1;
            }
         

        }
      return min;
    }
    private int helperFunc(int mid , int[] nums,int target){
        int sum = 0;
        double val = 0;
        for(int i : nums){
            val = Math.ceil((double)i/mid);
            sum+=val;

        }
        if(sum<=target){
            return 1;
        }else{
            return 2;
        }
    }
}