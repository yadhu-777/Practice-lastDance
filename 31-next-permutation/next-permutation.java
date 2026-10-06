class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;

        int idx = -1;
        for(int i = n-2;i>=0;i--){ // finding the dip;
            if(nums[i]<nums[i+1]){
                idx = i; 
                break;
            }
        }

        if(idx == -1){  // if no dip then reverse
            reverse(nums,0,n-1);
            return;
        }

        for(int i = n-1;i>idx;i--){   // find value thaat is grater athasn idx
            if(nums[i]>nums[idx]){
                swap(nums,i,idx);
                break;
            }
        }

        reverse(nums,idx+1,n-1); // swap after tyhe idx to make the bnext greatest permutaion;
        return;
        
    }

    public void reverse(int nums[],int start,int end){
        while(start<end){
        swap(nums,start,end);
            start++;
            end--;
        }
    }

    public void swap(int nums[],int start,int end){
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }
}
