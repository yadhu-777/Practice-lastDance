class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int cnt1 = 0;
        int cnt2  = 0;
        int elem1 = 0;
        int elem2 = 0;
        int n = nums.length;
         List<Integer> lst = new ArrayList<>();

        for(int i = 0;i<n;i++){
            if(cnt1 == 0 && nums[i]!= elem2){
                cnt1+=1;
                elem1 = nums[i];
            }else if(cnt2 == 0 && nums[i]!= elem1){
                cnt2+=1;
                elem2 = nums[i];
            }else if(elem1 == nums[i]){
                cnt1+=1;
            }else if(elem2 == nums[i]){
                cnt2+=1;
            }else{
                cnt2--;
                cnt1--;
            }
        }

cnt1 = 0;
cnt2 = 0;
        for(int i = 0;i<n;i++){
            if(elem1 == nums[i]){
                cnt1++;
               
            }else if(elem2 == nums[i]){
                cnt2++;

            }


        }
         if(cnt1>(n/3)){
                    lst.add(elem1);
                }
                                if(cnt2>n/3 && elem1 != elem2){
                    lst.add(elem2);
                }
        return lst;
        
    }
}