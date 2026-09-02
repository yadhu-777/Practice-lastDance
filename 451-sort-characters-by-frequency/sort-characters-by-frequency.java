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
            StringBuilder str = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : mpp2) {
            for (int i = 0; i < entry.getValue(); i++) {
                str.append(entry.getKey());
            }
        }

        return str.toString();

    }
}