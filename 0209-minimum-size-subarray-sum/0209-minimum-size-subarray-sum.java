class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // int min  = Integer.MAX_VALUE;
        // for(int i=0; i<nums.length; i++){
        //     int sum = 0;
        //     for(int j=i; j<nums.length; j++){
        //         sum += nums[j];

        //         if(sum >= target){
        //             int curr = j-i+1;
        //             min = Math.min(curr,min);
        //         }
        //     }
        // }
        // if(min == Integer.MAX_VALUE){
        //     return 0;
        // }
        // return min;

        int curr = 0;
        int min = Integer.MAX_VALUE;
        int low = 0;
        int high = 0;
        while(high < nums.length){
            curr += nums[high];
            high++;

            while(curr >= target){
                min = Math.min(min, high - low);
                curr -= nums[low];
                low++;
            }
        }
        if(min == Integer.MAX_VALUE){
            return 0;
        }
        return min;
    }
}