class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length ==0) return "";
String str = "";
        Arrays.sort(strs);
int str3 = Math.min(strs[0].length(),strs[strs.length-1].length());
        for(int i = 0;i<str3;i++){
            if(strs[0].charAt(i) == strs[strs.length-1].charAt(i)){
                str+=strs[0].charAt(i);
            }else{
                break;
            }
        }
        return str;
    }
}