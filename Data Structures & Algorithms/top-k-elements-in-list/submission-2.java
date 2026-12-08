class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i : nums){

            map.put(i, map.getOrDefault(i,0)+1);
        }

        List<Integer>[] bucket = new ArrayList[nums.length+1];

        for(int key : map.keySet()){
            int value = map.get(key);

            if(bucket[value] == null){
                bucket[value] = new ArrayList<>();
            }

            bucket[value].add(key);
        }

        int[] result = new int[k];
        int index = 0;
        for(int i = bucket.length-1; i>=0 ; i--){
            if (bucket[i]!=null){
                for(int num : bucket[i]){
                    result[index++] = num;

                    if(index==k)
                        return result;
                }
            }
        }
        return result;
    }
}
