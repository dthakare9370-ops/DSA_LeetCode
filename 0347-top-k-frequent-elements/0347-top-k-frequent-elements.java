class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        List<Integer> bucket[] = new List[n+1];

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(int key : map.keySet()){
            int freq = map.get(key);
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<Integer>();
            }
            bucket[freq].add(key);
        }

        int index = 0;
        int res[] = new int[k];
        for(int i=n;i>=0;i--){
            if (bucket[i] != null){
                for (int data : bucket[i]) {
                    res[index] = data;
                    index++;
                    if (index == k){
                        return res;
                    }
                }
            }  
        }
        return res;
    }
}