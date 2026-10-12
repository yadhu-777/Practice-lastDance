class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> lst = new ArrayList<>();
        Map<Integer,Integer> mpp = new TreeMap<>();

        for(int n : nums1){
            if(mpp.getOrDefault(n,0)>0){
                continue;
            }
            mpp.put(n,mpp.getOrDefault(n,0)+1);
        }
        for(int n : nums2){
             if(mpp.getOrDefault(n,0)>0){
               mpp.put(n,mpp.getOrDefault(n,0)+1);
            }

           
            
        }

        for(Map.Entry <Integer,Integer> entry: mpp.entrySet()){
            if(entry.getValue()>1){

  lst.add(entry.getKey());
            }
          
               
            
        }
       int[] arr = new int[lst.size()];

for (int i = 0; i < lst.size(); i++) {
    arr[i] = lst.get(i);
}
return arr;

       

        
        
    }
}