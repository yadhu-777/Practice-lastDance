class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        Map<Integer,Integer> mpp = new HashMap<>();
        List<Integer> lst = new ArrayList<>();

        for(int n2 : nums){
            mpp.put(n2,mpp.getOrDefault(n2,0)+1);

        }

        for(Map.Entry<Integer,Integer> entry : mpp.entrySet() ){
            if(entry.getValue()> (n/3)){
                lst.add(entry.getKey());
            }
        }

        return lst;
        
    }
}