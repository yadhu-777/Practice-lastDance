class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        List<List<Integer>>  lst2 = new ArrayList<>();
Arrays.sort(nums);
        for(int i = 0;i<n;i++){
            if(i>0 && nums[i]== nums[i-1]) continue;
            for(int j = i+1;j<n;j++){
                if(j>i+1 && nums[j]== nums[j-1]) continue;

                int start = j+1;
                int end = n-1;
                while(start<end){
                    long sum =(long) nums[i]+ nums[j] + nums[start] + nums[end];

                    if(sum == target){
                        List<Integer> lst = new ArrayList<>();
                        lst.add(nums[i]);
                         lst.add(nums[j]);
                          lst.add(nums[start]);
                           lst.add(nums[end]);
                           lst2.add(lst);
                           start++;
                           end--;
                           while(start<end && nums[start]== nums[start-1]) start++;
                            while(start<end && nums[end]== nums[end+1]) end--;


                    }else if(sum> target){
                        end--;
                    }else{
                        start++;
                    }
                }
                
            }
        }
        return lst2;
    }
}