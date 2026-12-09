class Solution {
    public boolean checkInclusion(String s1, String s2) {
         int k = s1.length();
         if( k > s2.length()){
            return false;
         }

         int[] freq1 = new int[26];
         int[] freq2 = new int[26];

         for(int i=0; i<k; i++){
            freq1[s1.charAt(i) - 'a']++;
         }
         for(int i=0; i<k; i++){
            freq2[s2.charAt(i) - 'a']++;
         }
         if(Arrays.equals(freq1,freq2)){
            return true;
         }

         int left = 0;
         int right = k;
         while(right < s2.length()){
                freq2[s2.charAt(left) - 'a']--;
                freq2[s2.charAt(right) - 'a']++;
                left++;
                right++;

                if(Arrays.equals(freq1,freq2)){
                    return true;
                }
         }
         return false;
    }
} 