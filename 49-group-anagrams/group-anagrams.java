class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> lst = new HashMap<>();

        for(String str : strs){
            char[] wrds = str.toCharArray();
            Arrays.sort(wrds);

            String key = new String(wrds);

            lst.putIfAbsent(key,new ArrayList<>());
            lst.get(key).add(str);
        }

        List<List<String>> grp = new ArrayList<>();

        for(List<String> groupss : lst.values()){
            grp.add(groupss);

        }
return grp;

    }
}