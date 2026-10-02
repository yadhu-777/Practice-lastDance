class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        int n = nums.length;
        Set<List<Integer>> lst2 = new HashSet<>();

        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                Set<Long> set = new HashSet<>();
                for(int k = j+1;k<n;k++){
                  
                   
                      long needed = (long)target  -((long)nums[i]+nums[j]+nums[k]);
                    if(set.contains(needed)){
                        List<Integer>  lst = new ArrayList<>();
                        lst.add(nums[i]);
                          lst.add(nums[j]);
                            lst.add(nums[k]);
                              lst.add((int)needed);
                              Collections.sort(lst);
                              lst2.add(lst);



                    }
                    set.add((long)nums[k]);

                }
            }
        }

        List<List<Integer>> lst3 = new ArrayList<>(lst2);
        return lst3;
        
    }
}