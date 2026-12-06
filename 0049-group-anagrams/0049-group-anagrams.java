class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String latest = new String(arr);
            if(map.containsKey(latest)){
                map.get(latest).add(str);
            }
            else{
                List<String> ans = new ArrayList<>();
                ans.add(str);
                map.put(latest,ans);
            }
        }
        List<List<String>> list = new ArrayList<>();
        for(String key : map.keySet()){
            list.add(map.get(key));
        }
        return list;
    }
}