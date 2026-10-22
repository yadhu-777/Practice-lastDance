class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int ind[] = new int[2];
        int elemIndx[][] = new int[n][2];

        for(int i = 0;i<n;i++){
            elemIndx[i][0] = nums[i];
            elemIndx[i][1] = i;
        }

        Arrays.sort(elemIndx,new Comparator<int[]>(){
            public int compare(int a[],int b[]){
                return Integer.compare(a[0],b[0]);
            }

        });

        int start = 0;
        int end = n-1;
        while(start<end){
            int sum = elemIndx[start][0] + elemIndx[end][0] ;
            if(sum == target){
                ind[0] = elemIndx[start][1];
                  ind[1] = elemIndx[end][1];
                  return ind;

            }else if(sum>target){
                end--;
            }if(sum<target){
                start++;
            }
        }

        return new int[]{-1,-1};
    }
}