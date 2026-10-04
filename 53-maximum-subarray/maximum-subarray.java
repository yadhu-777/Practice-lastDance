class Solution {
    public int maxSubArray(int[] nums) {
        int n   = nums.length;
        long maxx = Long.MIN_VALUE;
        long sum  = 0;

        for(int i = 0;i<n;i++){
            sum+= nums[i];
              if(maxx<sum){
                maxx = sum;
            }

            if(sum<0){
                sum = 0;
            }
          
        }

       

        return (int)maxx;
        
    }
}