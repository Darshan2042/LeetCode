class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        for(int i=0; i<k; i++){
            sum += arr[i];
        }
        int count = 0;
        if(sum / k >= threshold){
            count++;
        }
        int left = 0;
        int right = k;
        while(right < arr.length){
            sum -= arr[left];
            left++;

            sum += arr[right];
            right++;

            int curr = sum / k ;
            if(curr >= threshold){
                count++;
            }
        }
        return count;
    }
}