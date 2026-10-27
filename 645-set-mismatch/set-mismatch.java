class Solution {
    public int[] findErrorNums(int[] nums) {
        Map<Integer,Integer> mpp = new TreeMap<>();
int arr[] = new int[2]; 
int n = nums.length;
for(int n2 : nums){
    mpp.put(n2,mpp.getOrDefault(n2,0)+1);
}
for(Map.Entry<Integer,Integer> entry: mpp.entrySet() ){
    if(entry.getValue()>1){
        arr[0] = entry.getKey();
        break;
    }
}

for(int i = 1;i<=n;i++){
    if(!mpp.containsKey(i)){
        arr[1] =i;
    }
}
return arr;
    }
}