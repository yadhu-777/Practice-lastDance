class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int k2 = k%n;
        int k3  = n-k2;
        helper(nums,0,k3-1);
        helper(nums,k3,n-1);
        helper(nums,0,n-1);

      

        
    }
    public void helper(int[] nums,int start,int end){
        int strt = start;
        int endd = end;
        while(strt<endd){
            int temp = nums[strt];
            nums[strt] = nums[endd];
            nums[endd] = temp;

            strt++;
            endd--;
        }
    }
}