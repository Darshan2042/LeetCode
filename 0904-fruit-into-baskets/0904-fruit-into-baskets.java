class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int left = 0;
        int ans = 0;
        for(int right=0; right<fruits.length; right++){
            int cu = fruits[right];
            map.put(cu,map.getOrDefault(cu,0)+1);

            while(map.size() > 2){
                int f = fruits[left];
                map.put(f,map.get(f)-1);


                if(map.get(f) == 0){
                    map.remove(f);
                }

                left++;
            }
            ans = Math.max(ans,right-left+1);
        }
        return ans;
    }
}