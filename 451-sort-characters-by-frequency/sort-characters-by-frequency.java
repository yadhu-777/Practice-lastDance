class Solution {
    public String frequencySort(String s) {
        int arr[] = new int[256];
        for(int i = 0;i<s.length();i++){
            arr[s.charAt(i)]++;
        }

        Integer[] n = new Integer[256];
        for(int i =0;i<256;i++){
            n[i] = i;
        }
        Arrays.sort(n,(a,b)->arr[b]-arr[a]);

        String str ="";
        char ch  = ' ';
        for(int i : n){
            if(arr[i]>0){
          ch= (char)i;

                for (int j = 0; j < arr[i]; j++) {
                    str += ch;
                }
          
            }
              
          
        }
        return str;

    }
}