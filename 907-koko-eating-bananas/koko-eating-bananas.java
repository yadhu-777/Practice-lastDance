class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int max = Integer.MAX_VALUE;
        for (int i : piles) {
            max = Math.max(i, max);

        }
        int end = max;
        int ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            int val = helperFunc(mid, piles, h);
            if(val == 1){
                ans  = mid;
                end = mid-1;

            }else{
                start = mid+1;
            }

        }
        return ans;
    }

    private int helperFunc(int mid , int[] nums,int time){

        double sum = 0;
        for(int i : nums){
            sum+= Math.ceil((double)i/mid);
        }
        if(sum<=time){
            return 1;
        }else{
            return 0;
        }
    }
}