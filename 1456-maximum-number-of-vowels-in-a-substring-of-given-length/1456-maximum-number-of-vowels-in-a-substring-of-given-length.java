class Solution {
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = k;
        int count = 0;
        int max = 0;
        for(int i=0; i<k; i++){
            if(contains(s.charAt(i))){
                count++;
            }
        }
        max = count;
        while(right < s.length()){
            if(contains(s.charAt(left))){
                count--;
            }
            left++;

            if(contains(s.charAt(right))){
                count++;
            }
            right++;

            max = Math.max(count,max);
        }
        return max;
    }

    public boolean contains(char ch){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
            return true;
        }
        return false;
    }
}