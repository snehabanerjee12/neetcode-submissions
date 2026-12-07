class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> value = new HashMap<>();
        int[] result = new int[2] ;
        for (int i = 0; i< nums.length; i++){
            value.put(nums[i], i);
        }
        for(int i =0 ; i<nums.length; i++){
            int val = target - nums[i];
            if (value.containsKey(val)){
                int j = value.get(val);
                if (i!=j){
                result[0] = i;
                result[1] = j;
                break;
                }
            }
        }
        return result;
    }
}
