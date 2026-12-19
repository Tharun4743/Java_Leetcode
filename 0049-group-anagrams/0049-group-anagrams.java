class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> hm = new HashMap<>();

        for (String s : strs) {

            char[] ch = s.toCharArray();
            Arrays.sort(ch);

            String S1 = String.valueOf(ch);

            if (!hm.containsKey(S1)) {
                hm.put(S1, new ArrayList<>());
            }

            hm.get(S1).add(s);
        }

        return new ArrayList<>(hm.values());
    }
}