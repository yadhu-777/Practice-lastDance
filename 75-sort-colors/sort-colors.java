class Solution {
    public void sortColors(int[] nums) {
int ZeroCount = 0;
        int oneCount = 0;
        int twoCount = 0;
        if(nums.length == 0 || nums.length == 1)return;
        

         for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                ZeroCount+=1;
            }else if(nums[i] == 1){
                oneCount+=1;


            }else{
                twoCount+=1;
            }
         }

         for(int i = 0;i<ZeroCount;i++){
            nums[i]= 0;
         }
         for(int i = ZeroCount; i<ZeroCount+oneCount;i++){
            nums[i] = 1;
         }
         for(int i =ZeroCount+oneCount;i<ZeroCount+oneCount+twoCount;i++ ){
            nums[i] = 2;
            
         }
        
    }
}