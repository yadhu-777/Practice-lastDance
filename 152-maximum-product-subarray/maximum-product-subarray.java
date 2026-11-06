class Solution {
    public int maxProduct(int[] nums) {
        int maxx = Integer.MIN_VALUE;
        int n = nums.length;
        int max = 1;

        for(int i = 0;i<n;i++){
            max = 1;
            for(int j = i;j<n;j++){
                max *=nums[j];
                if(max>maxx){
                    maxx = max;
                }


            }
        }
        return maxx;
    }
}