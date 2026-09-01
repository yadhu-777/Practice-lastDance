class Solution {
    public boolean isAnagram(String s, String t) {
         if(s.length() != t.length())return false;
        int arr[] = new int[256];
         int arr2[] = new int[256];
        for(int i = 0 ;i<s.length();i++){
            arr[s.charAt(i)]++;
            arr2[t.charAt(i)]++;
        }
      

        for(int i = 0;i<s.length();i++){
            if(arr[s.charAt(i)] != arr2[s.charAt(i)]) return false;
        }

        return true;
    }
}