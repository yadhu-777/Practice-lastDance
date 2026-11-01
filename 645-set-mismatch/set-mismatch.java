class Solution {
    public int[] findErrorNums(int[] nums) {
        
        int n = nums.length;

        int x = 0;

        for(int i = 0;i<n;i++){
            x = x^nums[i];
            x = x^(i+1);
        }


        int xor = ( x) &( -x);

        x = 0;
        int y = 0;
        for(int i  = 0;i<n;i++){
            if((xor&nums[i])!=0){
                x = x^nums[i];
            }else{
                y = y^nums[i];
            }
        }
          for(int i  = 1;i<=n;i++){
            if((xor&i)!=0){
                x = x^i;
            }else{
                y = y^i;
            }
        }

        for(int i = 0;i<n;i++){
            if(nums[i]==x){
                return new int[]{x,y};
            }
        }

        return new int[]{y,x};
    }
}