class Solution {
    public List<Integer> getRow(int rowIndex) {
    
        List<Integer> lst = new ArrayList<>();
             lst.add(1);
            if(rowIndex == 0) return lst;
   
        long res = 1;

        for(int i=1;i<rowIndex;i++){
            res = res* (rowIndex-(i-1));
            res  = res / (i);
            lst.add((int)res);

        }
        lst.add(1);
        return lst;



        
    }
}