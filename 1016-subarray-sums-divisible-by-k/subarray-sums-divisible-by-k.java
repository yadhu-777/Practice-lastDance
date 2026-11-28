class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int count = 0;
        Map<Integer,Integer> mpp = new HashMap<>();
        mpp.put(0,1);


        for(int i= 0;i<n;i++){
            sum+=nums[i];


            int k2 = sum %k;
            if(k2<0){
                k2+=k;
            }

            count+=mpp.getOrDefault(k2,0);

            mpp.put(k2,mpp.getOrDefault(k2,0)+1);


        }
        return count;
    }
}