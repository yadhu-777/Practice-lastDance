class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> set = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        List<Integer> lst = new ArrayList<>();

        for(int n : nums1){
            set.add(n);
        }  for(int n : nums2){
            set2.add(n);
        }

        for(int n : set){
            if(set2.contains(n)){
                lst.add(n);
            }
        }
        int[] arr = new int[lst.size()];

        for(int i = 0;i<lst.size();i++){
            arr[i] = lst.get(i);

        }


        return arr;
    }
}