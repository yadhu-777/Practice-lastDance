class Solution {
    public int secondHighest(String s) {
     
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < s.length(); i++) {
          
            if (Character.isDigit(s.charAt(i))) {
                int val = s.charAt(i)-'0';
                if(largest<val){
                    secondLargest = largest;
                    largest = val;
                }else if(val>secondLargest && largest!=val){
                    secondLargest =  val;
                }



              

            }
        }
        if(secondLargest<0){
            return -1;
        }
       return secondLargest;
    }
}