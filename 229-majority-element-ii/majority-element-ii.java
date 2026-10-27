class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> lst = new ArrayList<>();
int cnt1 = 0;
int cnt2 = 0;
int elem1 = Integer.MIN_VALUE;
int elem2 =Integer.MIN_VALUE;
int n = nums.length;

        for(int i = 0;i<n;i++){
            if(cnt1 == 0 && nums[i] != elem2){
                elem1  = nums[i];
                cnt1=1;
            }else if(cnt2 == 0 && nums[i] != elem1){
                elem2 = nums[i];
                cnt2=1;
            }else if(elem1 == nums[i]){
              cnt1++;

            }else if(elem2 == nums[i]){
            cnt2++;
            }else{
            cnt1--;
            cnt2--;
            }
        }
cnt1 = 0;
cnt2 = 0;
        for(int i = 0;i<n;i++){
            if(elem1 == nums[i]){
                cnt1++;
            }

        }
        for(int i = 0;i<n;i++){
            if(elem2 == nums[i]){
                cnt2++;
            }

        }

        if(cnt1 > n/3){
            lst.add(elem1);
        }
         if(cnt2 > n/3 && elem1 != elem2){
            lst.add(elem2);
        }
        return lst;
    }
}