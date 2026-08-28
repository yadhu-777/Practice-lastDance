class Solution {
    public String largestOddNumber(String num) {

     

        for(int num2 = num.length()-1;num2>=0;num2--){
            int num3 = num.charAt(num2)-'0';
            if(num3 %2 !=0){
                return num.substring(0,num2+1);
            }
        }
        return "";
        
    }
}