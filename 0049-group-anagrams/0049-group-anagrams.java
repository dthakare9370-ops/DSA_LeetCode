class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();

        HashMap<String,List> map = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            char key[] = strs[i].toCharArray();
            Arrays.sort(key);
            String k = new String(key);
            if(!map.containsKey(k)){
                map.put(k,new ArrayList<String>());
            }

            map.get(k).add(strs[i]);
        }

        for(String keys : map.keySet()){
            ans.add(map.get(keys));
        }
        return ans;
    }
}