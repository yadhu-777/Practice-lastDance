class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int num=0;
        for(int n  : nums){
            if(cnt == 0){
                num = n;

            }
            if(n == num){
                cnt++;
            }else{
                cnt--;
            }
        }
        return num;
    }
}