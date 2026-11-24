class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int sum = 0;
        Map<Integer,Integer> mpp= new HashMap<>();
        mpp.put(0,1);

        for(int i =0;i<n;i++){

            sum+=nums[i];
            int k2 = sum-k;

            if(mpp.containsKey(k2)){
                count+=mpp.get(k2);
            }


            mpp.put(sum,mpp.getOrDefault(sum,0)+1);

        }

        return count;
    }
}