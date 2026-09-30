class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        
        int n = nums.length;

        Set<List<Integer>> set2 = new HashSet<>();
      


        for(int i = 0;i<n;i++){
              Set<Integer> set = new HashSet<>();
            for(int  j = i+1;j<n;j++){
                int third = -(nums[i]+nums[j]);
                if(set.contains(third)){
                    List<Integer> lst2 = new ArrayList<>();
                    lst2.add(nums[i]);
                    lst2.add(nums[j]);
                    lst2.add(third);
                    Collections.sort(lst2);
                    set2.add(lst2);

                }
                   set.add(nums[j]);
            }
        }
         List<List<Integer>> ans = new ArrayList<>(set2);
        return ans;
        
    }
}