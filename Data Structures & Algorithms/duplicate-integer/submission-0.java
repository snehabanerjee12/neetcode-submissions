class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> duplicate = new HashMap<>();
        for (int i: nums){
            if (duplicate.containsKey(i)){
                return true;
            }
            else
            {
                duplicate.put(i, 1);
            }
        }
        return false;
    }
}