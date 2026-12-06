class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> a[0] - b[0]);
        List<int[]> list = new ArrayList<>();
        int[] st = intervals[0];
        list.add(st);
        for(int[] curr : intervals){
            if(curr[0] <= st[1]){
                st[1] = Math.max(curr[1] , st[1]);
            }else{
                st = curr;
                list.add(st);
            }
        }
        int[][] ans = new int[list.size()][];
        for(int i=0; i<ans.length; i++){
            ans[i] = list.get(i);
        }
        return ans;

    }
}