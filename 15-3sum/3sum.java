class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
         Set<List<Integer>> set2 = new HashSet<>();
       

        for(int i = 0;i<n;i++){
             Set<Integer> set = new HashSet<>();
            for(int j = i+1;j<n;j++){

                int target = -(nums[j]+nums[i]);
                if(set.contains(target)){
                    List<Integer> lst = new ArrayList<>();
                    lst.add(nums[i]);
                     lst.add(nums[j]);
                      lst.add(target);
                        Collections.sort(lst);
                set2.add(lst);
                }

              
set.add(nums[j]);



            }
        }

        List<List<Integer>> lst2 = new ArrayList<>(set2);
        return lst2;
    }
}