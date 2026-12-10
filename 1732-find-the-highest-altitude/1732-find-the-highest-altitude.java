class Solution {
    public int largestAltitude(int[] gain) {
        int[] pre = new int[gain.length+1];
        for(int i=1; i<pre.length; i++){
            pre[i] = pre[i-1] + gain[i-1];
        }
        int ans = 0;
        for(int num : pre){
            ans = Math.max(num, ans);
        }
        return ans;
    }
}