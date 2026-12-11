class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int miny = Integer.MAX_VALUE;
        int maxy = Integer.MIN_VALUE;
        int ans = -1;

        for(int i:bloomDay){
            miny = Math.min(miny,i);
            maxy = Math.max(maxy,i);
        }


        int start = miny;
        int end = maxy;

        while(start<=end){
            int mid = start+(end-start)/2;

            int val = helperFunc(mid,bloomDay,k);
            if(val >=m){
                end = mid-1;
                ans = mid;

            }else{
                 start = mid+1;
            }
        }
        return ans;
    }
    private int helperFunc(int day,int[] nums, int adj){
        int count = 0;
        int freq = 0;

        for(int i : nums){
            if(day>=i){
                count++;
            }else{
                freq+=count/adj;
                count=0;
            }
        }
        freq+=count/adj;
        return freq;
    }
}