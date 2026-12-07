class Solution {
    public boolean isAnagram(String s, String t) {
        Map <Character, Integer> count = new HashMap<>();

        for (char c: s.toCharArray()){
            if (count.containsKey(c)){
                int val = count.get(c);
                count.put(c,val+1);
            }
            else{
                count.put(c,1);
            }
        }

        for (char c: t.toCharArray()){
            if (!count.containsKey(c))
                return false;
            else {
                int val = count.get(c);
                if(val>0){
                    count.put(c,val-1);
                }
                else{
                return false;
                }
            }
        }

        for (int value : count.values()) {
            if (value != 0)
                return false;
        }
        return true;
    }
}
