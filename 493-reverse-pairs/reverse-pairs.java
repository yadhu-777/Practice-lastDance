class Solution {
    public int reversePairs(int[] nums) {
        return mergesort(nums,0,nums.length-1);
    }

    public int countingpair(int[] nums,int low,int mid,int high){
        int j = mid+1;
        int cnt = 0;
        for(int i = low;i<=mid;i++){
            while(j<=high &&(long) nums[i]>2L*nums[j]){
                j++;
            }
            cnt+= j-(mid+1);
        }
        return cnt;
    }
    public void merge(int[] nums, int low,int mid, int high){
        int i = mid+1;
        int start = low;
        int[] temp = new int[(high-low)+1];
        int j = 0;

        while(start<=mid && i<=high){
            if(nums[start]<=nums[i]){
                temp[j] = nums[start];
                start++;
            }else{
                temp[j] = nums[i];
                i++;
            }
            j++;
        }

        while(start<=mid){
            temp[j++] = nums[start++];
        }
        while(i<=high){
            temp[j++] = nums[i++];
        }

        for(int p  = low,k = 0;p<=high;p++,k++){
            nums[p] = temp[k];
        }
    }


    public int mergesort(int[] nums, int low ,int high){
        int cnt = 0;
        if(low>=high){
            return cnt;
        }
        int mid = (low+high)/2;
       cnt+=  mergesort(nums,low,mid);
      cnt+=   mergesort(nums,mid+1,high);
      cnt+= countingpair(nums,low,mid,high);
      merge(nums,low,mid,high);
      return cnt;
        
    }
}