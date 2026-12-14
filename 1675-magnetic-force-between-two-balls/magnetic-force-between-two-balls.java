class Solution {
    public int maxDistance(int[] position, int m) {
        int  start = 1;
        int ans  = -1;
Arrays.sort(position);
        int max = Integer.MIN_VALUE;

        for(int i : position){
            max = Math.max(max,i);
        }
        int end = max;

        while(start<=end){

            int mid = start+(end-start)/2;

            if(helperFunc(mid,position,m)){
                start = mid+1;
                ans =Math.max(ans,mid);
               
            }else{
                end = mid-1;
            }



        }
        return end;
    }
    private boolean helperFunc(int val,int[] nums,int m){
        int n = nums.length;
        int startVal = nums[0];
        int balls = 1;

     for(int i = 1; i<n;i++){
        if(nums[i]-startVal >=val){
            balls++;
            startVal = nums[i];

        }
       

     }
      if(balls>=m) return true;
        return false;
    }
}