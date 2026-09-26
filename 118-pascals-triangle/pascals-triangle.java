class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> lst = new ArrayList<>();

        for(int i = 1;i<=numRows;i++){
            pascalHelper(lst,i);

        }
        return lst;
        
    }
    public void pascalHelper(List<List<Integer>> lst, int r){
        List<Integer> lstTwo = new ArrayList<>();
        lstTwo.add(1);
        int res = 1;

        for(int i = 1;i<r;i++){
            res = res *( r-i);
            res = res/i;
            lstTwo.add(res);


        }
        lst.add(lstTwo);


    }
}