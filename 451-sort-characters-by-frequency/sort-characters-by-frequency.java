class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> mpp = new HashMap<>();
        for (char ch : s.toCharArray()) {
            mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);

        }
        List<Map.Entry<Character, Integer>> mpp2 = new ArrayList<>(mpp.entrySet());
        mpp2.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue();
            }
            return a.getValue() - b.getValue();
        });
        String str = "";
        for (Map.Entry<Character, Integer> l : mpp2) {
           for(int i = 0;i<l.getValue();i++){
             str += String.valueOf(l.getKey());
           }
        }
        return str;

    }
}