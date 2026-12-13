class Solution {
    public int splitArray(int[] nums, int k) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int ans = 0;

        for (int num : nums) {
            sum += num;
            max = Math.max(max, num);
        }
        int start = max;
        int end = sum;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if(helperFunc(mid,nums,k)){
                ans = mid;
                end = mid-1;

            }else{
                start = mid+1;
            }

        }
        return (ans);
    }

    private boolean helperFunc(int val, int[] nums, int k) {

        int painters = 1;
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
            if (totalSum > val) {
                painters++;
                totalSum = num;

            }
            if (painters > k)
                return false;
        }
        return true;
    }
}