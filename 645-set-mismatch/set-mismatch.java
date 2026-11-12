class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int xr1 = 0;
        int xr2 = 0;
        for (int i = 0; i < n; i++) {
            xr1 = xr1 ^ nums[i];
            xr2 = xr2 ^ (i + 1);
        }

        int xor = xr1 ^ xr2;

        int xorr = xor & -(xor);
        int x = 0;
        int y = 0;
        for (int i = 0; i < n; i++) {
            if ((nums[i]& xorr) != 0) {
                x = x ^ nums[i];
            } else {
                y = y ^ nums[i];
            }
        }
        for (int i = 1; i <= n; i++) {
            if ((i & xorr) != 0) {
                x = x ^ i;
            } else {
                y = y ^ i;
            }
        }
int cnt = 0;
        for(int i = 0;i<n;i++){
            if(x == nums[i]){
                cnt++;
            }
            if(cnt>1){
                return new int[]{x,y};
            }
        }
        return new int[]{y,x};

    }
}