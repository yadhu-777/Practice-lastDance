class Solution {
    public int longestConsecutive(int[] nums) {
        int count = 1;
        int longest = 0;

        Arrays.sort(nums);
        int n = nums.length;
int lastSmallest = Integer.MIN_VALUE;
        for(int i = 0;i<n;i++){
            
            if((nums[i]-1) == lastSmallest){
                count++;
                lastSmallest = nums[i];

            }else if(nums[i] != lastSmallest){
                lastSmallest = nums[i];
                count = 1;
            }
            if(count> longest){
                longest  = count;
            }
        }
        return longest;

    }
}