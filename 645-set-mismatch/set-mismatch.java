class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        long s = (long) n*(n+1)/2;
        long sn =(long) n* (n+1)* (2*n+1)/6;
        long s2 = 0;
         long sn2 = 0;

        for(int i = 0;i<n;i++){
             s2 += (long)nums[i];
        }
         for(int i = 0;i<n;i++){
             sn2 += (long)nums[i] * nums[i];
        }

        long val1 = s2 - s;
        long val2 = sn2 - sn;


        val2 = val2/val1;

        long x = (val1 + val2)/2;
        long y = val2 - x;

        return new int[]{(int)x,(int)y};

    }
}