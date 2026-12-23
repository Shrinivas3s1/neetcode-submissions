class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket = new List[nums.length + 1];
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            freqMap.put(nums[i],freqMap.getOrDefault(nums[i],0)+1);
        }

        for(Integer key : freqMap.keySet()){
            int frequency = freqMap.get(key);
            if(bucket[frequency] == null){
                bucket[frequency] = new ArrayList<>();
            }

            bucket[frequency].add(key);
        }

        int counter=0;
        int[] res = new int[k];
        for(int j=nums.length; j>=0 && counter < k; j--){
            if(bucket[j] != null){
                for(Integer l : bucket[j]){
                    res[counter++] = l;
                }
            }
        }

        return res;
    }
}
