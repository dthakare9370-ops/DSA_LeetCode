class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List> map = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            char keyArray[] = strs[i].toCharArray();
            Arrays.sort(keyArray);

            String key = new String(keyArray);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<String>());
            }

            map.get(key).add(strs[i]);
        }

        List<List<String>> ans = new ArrayList<>();
        for(String key : map.keySet()){
            ans.add(map.get(key));
        }

        return ans;
    }
}