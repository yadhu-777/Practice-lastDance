class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;

        int xor = 0;

        for(int i = 1;i<=n;i++){
            xor = xor^i;
        }
        for(int i = 0;i<n;i++){
            xor = xor^nums[i];
        }

        int bit = (xor)&(-xor);

        int x = 0;
        int y = 0;

        for(int i = 0;i<n;i++){
            if((nums[i]&bit)!=0){
                x = x^nums[i];
            }else{
                y = y^nums[i];
            }
        }

        for(int i = 1;i<=n;i++){
            if((i&bit)!=0){
                x = x^i;
            }else {
                y = y^i;
            }
        }

        for(int i = 0;i<n;i++){
            if(nums[i] == x){
                return new int[]{x,y};
            }
               
            
        }
       return new int[]{y,x};
    }
}