class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> check = new HashMap<>();

        for (String S: strs){
            char[] ch = S.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            if(!check.containsKey(key)){
                check.put(key, new ArrayList<>());
            }
            check.get(key).add(S);
        }

        return new ArrayList<>(check.values());
    }
}
