class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int count1  = 0;
        int count2 = 0;
        int elem1 = 0;
        int elem2 = 0;
        int j = 0;
        int n = nums.length;
        List<Integer> lst  = new ArrayList<>();

        while(j<n){
            if(count1 ==0 && nums[j]!= elem2){
                elem1 = nums[j];
                count1 = 1;
            }else if(count2 == 0 && nums[j]!= elem1){
                elem2 = nums[j];
                count2 = 1;
            }else if (elem1 == nums[j]){
                count1++;
            }else if(elem2 == nums[j]){
                count2++;
            }else{
                count1--;
                count2--;
            }
            j++;
        }

        if(count1>0){
            count1 = 0;
            for(int i = 0;i<n;i++){
                if(nums[i]== elem1){
                    count1++;
                }
            }
            if(count1>(n/3)){
                lst.add(elem1);

            }
        } if(count2>0){
              count2 = 0;
            for(int i = 0;i<n;i++){
                if(nums[i]== elem2){
                    count2++;
                }
            }
            if(count2>(n/3)){
                lst.add(elem2);

            }
        }
return lst;
    }
}