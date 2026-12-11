class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int ans = -1;

        for(int i : weights){
            sum+=i;
            max = Math.max(max,i);
        }

        int start = max;
        int end = sum;

        while(start<=end){
            int mid = start+(end-start)/2;

            int val = helperFunc(mid,weights,days);
            if(val ==1){
end = mid-1;
ans = mid;
            }else{
                start = mid+1;
            }
        }
return ans;

    }

    private int helperFunc(int cap , int[] nums , int days){
        int requiredDays = 1;
        int sum  = 0;
        for(int i : nums){
            if(sum+i>cap){
                sum = i;
                requiredDays++;
            }else{
                sum+=i;
            }
          
        }
          if(requiredDays<=days) return 1;
            else return 0;
    }
}