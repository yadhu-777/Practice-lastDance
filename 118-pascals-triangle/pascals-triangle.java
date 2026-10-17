class Solution {
    public List<List<Integer>> generate(int numRows) {
         List<List<Integer>> lst = new ArrayList<>();

        for(int i = 1;i<=numRows;i++){
            pascalHelper(i,lst);
        }
        return lst;

    }
    public void pascalHelper(int r , List<List<Integer>> lst){
        List<Integer> lst2 = new ArrayList<>();
        lst2.add(1);
       
        if(r == 1){
             lst.add(lst2);
             return ;
        } 
        
        long result = 1;

        for(int i = 1;i<r;i++){
            result = result *(r-i);
            result = result/i;
             lst2.add((int)result);


        }
        lst.add(lst2);
        return;

    }
}