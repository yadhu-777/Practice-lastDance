class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
int max = 0;
        int n = nums.length;
        for(int i = 0;i<n;i++){
            set.add(nums[i]);

        }

        for(int s : set){
            if(!set.contains(s-1)){
                int num = s+1;
                int count = 1;

                while(set.contains(num)){
                    count++;
                    num++;
                }
                if(count>max){
                    max = count;
                }
            }
        }
        return max;
    }
}