class Solution {
    public int secondHighest(String s) {

        int firstLargest = -1;
        int secondLargest = -1;
        int n  = s.length();

        for(int i = 0;i<n;i++){
            char str = s.charAt(i);
            if(Character.isDigit(str)){
                int num = s.charAt(i)-'0';
                if(num > firstLargest){
                    secondLargest = firstLargest;
                    firstLargest = num;
                }else if(num> secondLargest && num!= firstLargest){
                    secondLargest = num;
                }
            }
        }

        return secondLargest;
    }
}