class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int n  = nums.length;

        for(int num : nums){
            set.add(num);
        }

        int i = 0;
        for(int n2 : set){
            nums[i] = n2;
            i++;
        }
      Arrays.sort(nums,0,set.size());

        return set.size();
        
    }
}