class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> lst = new ArrayList<>();
        lst.add(1);
        if(rowIndex == 0) return lst;
        long result = 1;
        

        for(int i= 1;i<rowIndex;i++){
            result = result * (rowIndex+1-i);
            result = result/i;
            lst.add((int)result);
        }

        lst.add(1);
       
         

        return  lst;
    }
}